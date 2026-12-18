package app.autotap

import android.content.Context
import android.content.res.AssetManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Point
import android.net.Uri
import android.view.WindowManager
import android.provider.OpenableColumns
import app.autotap.core.Action
import app.autotap.core.Condition
import app.autotap.core.Detect
import app.autotap.core.Event
import app.autotap.core.Frame
import app.autotap.core.ImageStore
import app.autotap.core.Json
import app.autotap.core.Scenario
import java.io.File
import java.nio.ByteBuffer
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import org.json.JSONObject

/**
 * Mỗi kịch bản là một thư mục:  scenarios/<tên>/scenario.json  +  scenarios/<tên>/images/(các file PNG)
 * Nằm ở Android/data/app.autotap/files/scenarios (bộ nhớ trong của app nếu máy không có bộ nhớ ngoài).
 */
object Store {
    fun root(ctx: Context): File =
        File(ctx.getExternalFilesDir(null) ?: ctx.filesDir, "scenarios").also { it.mkdirs() }

    fun dir(ctx: Context, name: String) = File(root(ctx), name)
    fun file(ctx: Context, name: String) = File(dir(ctx, name), "scenario.json")
    fun imageFile(ctx: Context, name: String, img: String) = File(dir(ctx, name), "images/$img")

    fun list(ctx: Context): List<String> =
        root(ctx).listFiles()?.filter { File(it, "scenario.json").exists() }?.map { it.name }?.sorted()
            ?: emptyList()

    fun load(ctx: Context, name: String): Scenario = Json.parse(file(ctx, name).readText())

    fun save(ctx: Context, name: String, sc: Scenario) {
        file(ctx, name).apply { parentFile?.mkdirs() }.writeText(Json.toJson(sc))
    }

    fun create(ctx: Context): String {
        var i = 1
        while (dir(ctx, "Kịch bản $i").exists()) i++
        val name = "Kịch bản $i"
        save(ctx, name, Scenario(name = name))
        return name
    }

    /** Lần chạy đầu: chép các kịch bản đóng sẵn trong APK (assets/scenarios) ra bộ nhớ. */
    fun seed(ctx: Context) {
        val am = ctx.assets
        for (n in am.list("scenarios") ?: emptyArray()) {
            val d = dir(ctx, n)
            if (!d.exists()) copyAsset(am, "scenarios/$n", d)
        }
    }

    private fun copyAsset(am: AssetManager, path: String, out: File) {
        val kids = am.list(path)
        if (kids.isNullOrEmpty()) {
            out.parentFile?.mkdirs()
            am.open(path).use { i -> out.outputStream().use { o -> i.copyTo(o) } }
        } else {
            out.mkdirs()
            for (k in kids) copyAsset(am, "$path/$k", File(out, k))
        }
    }

    /** Nhập ảnh từ bên ngoài (thư viện ảnh, file manager...) và lưu thành PNG trong kịch bản. */
    fun importImage(ctx: Context, name: String, uri: Uri): String? {
        return try {
            val bmp = ctx.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it) }
                ?: return null
            val n = "u${System.currentTimeMillis()}.png"
            val f = imageFile(ctx, name, n)
            f.parentFile?.mkdirs()
            f.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
            n
        } catch (e: Exception) {
            null
        }
    }

    // ======================= nhập / xuất zip =======================

    fun displayName(ctx: Context, uri: Uri): String {
        val n = runCatching {
            ctx.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
                if (it.moveToFirst()) it.getString(0) else null
            }
        }.getOrNull() ?: uri.lastPathSegment ?: "Kịch bản"
        return n.substringAfterLast('/').removeSuffix(".zip").removeSuffix(".ZIP").ifBlank { "Kịch bản" }
    }

    private fun uniqueName(ctx: Context, base: String): String {
        val b = base.replace(Regex("[\\\\/:*?\"<>|]"), "_").trim().ifEmpty { "Kịch bản" }
        if (!dir(ctx, b).exists()) return b
        var i = 2
        while (dir(ctx, "$b ($i)").exists()) i++
        return "$b ($i)"
    }

    /** Xuất kịch bản thành file zip: ten/scenario.json và ten/images/... */
    fun exportZip(ctx: Context, name: String, out: Uri) {
        val d = dir(ctx, name)
        val os = ctx.contentResolver.openOutputStream(out) ?: throw IllegalStateException("Không ghi được file")
        ZipOutputStream(os.buffered()).use { z ->
            d.walkTopDown().filter { it.isFile }.forEach { f ->
                val rel = f.relativeTo(d).path.replace(File.separatorChar, '/')
                z.putNextEntry(ZipEntry("$name/$rel"))
                f.inputStream().use { it.copyTo(z) }
                z.closeEntry()
            }
        }
    }

    private fun readZip(ctx: Context, uri: Uri): LinkedHashMap<String, ByteArray> {
        val m = LinkedHashMap<String, ByteArray>()
        var total = 0L
        val ins = ctx.contentResolver.openInputStream(uri) ?: throw IllegalStateException("Không mở được file")
        ZipInputStream(ins.buffered()).use { z ->
            while (true) {
                val e = z.nextEntry ?: break
                if (e.isDirectory) continue
                val b = z.readBytes()
                total += b.size
                if (total > 300L * 1024 * 1024) throw IllegalStateException("File zip quá lớn")
                m[e.name.replace('\\', '/')] = b
            }
        }
        return m
    }

    /** Nhập zip: nhận cả zip do AutoTap xuất ra lẫn zip kịch bản của Smart AutoClicker. Trả về tên kịch bản mới. */
    fun importZip(ctx: Context, uri: Uri): String {
        val files = readZip(ctx, uri)
        val zipName = displayName(ctx, uri)
        val sc = files.keys.firstOrNull { it == "scenario.json" || it.endsWith("/scenario.json") }
        return if (sc != null) importNative(ctx, files, sc, zipName) else importSmart(ctx, files, zipName)
    }

    private fun importNative(ctx: Context, files: Map<String, ByteArray>, sc: String, zipName: String): String {
        Json.parse(String(files.getValue(sc), Charsets.UTF_8))
        val prefix = sc.removeSuffix("scenario.json")
        val base = prefix.trimEnd('/').substringAfterLast('/').ifEmpty { zipName }
        val name = uniqueName(ctx, base)
        val d = dir(ctx, name)
        val root = d.canonicalPath + File.separator
        try {
            for ((k, v) in files) {
                if (!k.startsWith(prefix)) continue
                val rel = k.removePrefix(prefix)
                val f = File(d, rel)
                if (!f.canonicalPath.startsWith(root)) continue
                f.parentFile?.mkdirs()
                f.writeBytes(v)
            }
        } catch (e: Exception) {
            d.deleteRecursively()
            throw e
        }
        return name
    }

    /** Zip gốc của Smart AutoClicker: một file .json kịch bản và các file ảnh thô Condition_* (RGBA). */
    private fun importSmart(ctx: Context, files: Map<String, ByteArray>, zipName: String): String {
        val jk = files.keys.firstOrNull { it.endsWith(".json") }
            ?: throw IllegalStateException("Không thấy scenario.json hay file kịch bản .json trong zip")
        val folder = jk.substringBeforeLast('/', "")
        val d = JSONObject(String(files.getValue(jk), Charsets.UTF_8))
        val sj = d.getJSONObject("scenario")
        val evs = sj.getJSONArray("events")
        val name = uniqueName(ctx, sj.optJSONObject("scenario")?.optString("name", zipName)?.ifBlank { zipName } ?: zipName)
        val out = dir(ctx, name)
        try {
            val events = ArrayList<Event>()
            val written = HashSet<String>()
            for (i in 0 until evs.length()) {
                val e = evs.getJSONObject(i)
                val ev = e.getJSONObject("event")
                val idx = HashMap<Int, Int>()
                val conds = ArrayList<Condition>()
                val cs = e.getJSONArray("conditions")
                for (j in 0 until cs.length()) {
                    val c = cs.getJSONObject(j)
                    idx[c.getInt("id")] = conds.size
                    val path = c.getString("path")
                    val img = path.replace("Condition_", "c").replace("-", "m") + ".png"
                    val l = c.getInt("areaLeft"); val t = c.getInt("areaTop")
                    val r = c.getInt("areaRight"); val b = c.getInt("areaBottom")
                    if (written.add(img)) {
                        val key = if (folder.isEmpty()) path else "$folder/$path"
                        val raw = files[key] ?: throw IllegalStateException("Thiếu file ảnh $path")
                        val w = r - l; val h = b - t
                        if (w <= 0 || h <= 0 || raw.size != w * h * 4) {
                            throw IllegalStateException("Ảnh $path sai kích thước (${raw.size} byte, cần ${w}x${h}x4)")
                        }
                        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                        bmp.copyPixelsFromBuffer(ByteBuffer.wrap(raw))
                        val f = File(out, "images/$img")
                        f.parentFile?.mkdirs()
                        f.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
                    }
                    conds.add(
                        Condition(
                            name = c.optString("name", "Condition"),
                            image = img,
                            detect = when (c.optInt("detectionType", 2)) {
                                1 -> Detect.EXACT
                                3 -> Detect.IN_AREA
                                else -> Detect.WHOLE_SCREEN
                            },
                            threshold = c.optInt("threshold", 15),
                            expect = c.optBoolean("shouldBeDetected", true),
                            area = listOf(l, t, r, b),
                            search = if (c.has("detectionAreaLeft")) listOf(
                                c.getInt("detectionAreaLeft"), c.getInt("detectionAreaTop"),
                                c.getInt("detectionAreaRight"), c.getInt("detectionAreaBottom"),
                            ) else null,
                        ),
                    )
                }
                val raws = e.getJSONArray("actions")
                val list = (0 until raws.length()).map { raws.getJSONObject(it).getJSONObject("action") }
                    .sortedBy { it.optInt("priority", 0) }
                val acts = ArrayList<Action>()
                for (a in list) {
                    val nm = a.optString("name", "")
                    when (a.optString("type")) {
                        "PAUSE" -> acts.add(Action(type = "WAIT", name = nm, ms = a.optInt("pauseDuration", 0)))
                        "CLICK" -> acts.add(
                            if (a.optString("clickPositionType") == "ON_DETECTED_CONDITION") {
                                Action(
                                    type = "CLICK", name = nm, holdMs = a.optInt("pressDuration", 100),
                                    on = "DETECTED", cond = idx[a.optInt("clickOnConditionId", -1)] ?: -1,
                                )
                            } else {
                                Action(
                                    type = "CLICK", name = nm, holdMs = a.optInt("pressDuration", 100),
                                    x = a.optInt("x", 0), y = a.optInt("y", 0),
                                )
                            },
                        )
                        "SWIPE" -> acts.add(
                            Action(
                                type = "SWIPE", name = nm, ms = a.optInt("swipeDuration", 300),
                                x = a.optInt("fromX"), y = a.optInt("fromY"),
                                x2 = a.optInt("toX"), y2 = a.optInt("toY"),
                            ),
                        )
                        "INTENT" -> acts.add(
                            Action(
                                type = "INTENT", name = nm,
                                component = a.optString("componentName", ""), flags = a.optInt("flags", 0),
                            ),
                        )
                    }
                }
                events.add(
                    Event(
                        name = ev.optString("name", "Event"),
                        enabled = ev.optBoolean("enabledOnStart", true),
                        op = if (ev.optInt("conditionOperator", 1) == 1) "AND" else "OR",
                        conditions = conds,
                        actions = acts,
                    ),
                )
            }
            save(
                ctx, name,
                Scenario(
                    name = name,
                    screenWidth = d.optInt("screenWidth", 960),
                    screenHeight = d.optInt("screenHeight", 540),
                    events = events,
                ),
            )
        } catch (e: Exception) {
            out.deleteRecursively()
            throw e
        }
        return name
    }

    /** Cạnh dài nhất của màn hình thật (px). */
    @Suppress("DEPRECATION")
    fun realMax(ctx: Context): Int {
        val p = Point()
        (ctx.getSystemService(Context.WINDOW_SERVICE) as WindowManager).defaultDisplay.getRealSize(p)
        return maxOf(p.x, p.y)
    }
}

class AndroidImages(private val dir: File) : ImageStore {
    private val cache = HashMap<String, Frame>()

    @Synchronized
    fun clear() = cache.clear()

    @Synchronized
    override fun load(name: String, scalePct: Int): Frame? {
        val key = "$name@$scalePct"
        cache[key]?.let { return it }
        val f = File(dir, "images/$name")
        if (!f.exists()) return null
        var b = BitmapFactory.decodeFile(f.path) ?: return null
        if (scalePct != 100) {
            val w = maxOf(1, b.width * scalePct / 100)
            val h = maxOf(1, b.height * scalePct / 100)
            b = Bitmap.createScaledBitmap(b, w, h, true)
        }
        val px = IntArray(b.width * b.height)
        b.getPixels(px, 0, b.width, 0, 0, b.width, b.height)
        val fr = Frame(b.width, b.height, px)
        cache[key] = fr
        return fr
    }
}
