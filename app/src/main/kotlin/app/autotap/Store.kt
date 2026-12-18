package app.autotap

import android.content.Context
import android.content.res.AssetManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Point
import android.net.Uri
import android.view.WindowManager
import app.autotap.core.Frame
import app.autotap.core.ImageStore
import app.autotap.core.Json
import app.autotap.core.Scenario
import java.io.File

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
