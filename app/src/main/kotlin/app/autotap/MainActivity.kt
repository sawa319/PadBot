@file:OptIn(ExperimentalMaterial3Api::class)

package app.autotap

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.autotap.core.Action
import app.autotap.core.Condition
import app.autotap.core.Detect
import app.autotap.core.Event
import app.autotap.core.Json
import app.autotap.core.Scenario
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    private var tick by mutableIntStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Store.seed(this)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) { App(tick) }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        tick++
    }
}

// ======================= trạng thái chỉnh sửa =======================

class Editor(private val ctx: Context, val folder: String) {
    var sc by mutableStateOf(Store.load(ctx, folder))
    private val h = Handler(Looper.getMainLooper())
    private val saver = Runnable { Store.save(ctx, folder, sc) }

    /** Sửa xong tự lưu sau 0,5 giây; dịch vụ đang chạy sẽ tự nạp lại. */
    fun update(f: (Scenario) -> Scenario) {
        sc = f(sc)
        h.removeCallbacks(saver)
        h.postDelayed(saver, 500)
    }

    fun save() {
        h.removeCallbacks(saver)
        Store.save(ctx, folder, sc)
    }
}

fun Scenario.mapEvent(i: Int, f: (Event) -> Event) =
    copy(events = events.mapIndexed { j, e -> if (j == i) f(e) else e })

fun <T> List<T>.moved(i: Int, d: Int): List<T> {
    val j = i + d
    if (j < 0 || j >= size) return this
    val m = toMutableList()
    val t = m.removeAt(i)
    m.add(j, t)
    return m
}

fun <T> List<T>.replaced(i: Int, v: T): List<T> = mapIndexed { j, x -> if (j == i) v else x }
fun <T> List<T>.without(i: Int): List<T> = filterIndexed { j, _ -> j != i }

// ======================= điều hướng =======================

@Composable
fun App(tick: Int) {
    val ctx = LocalContext.current
    var folder by remember { mutableStateOf<String?>(null) }
    var evIdx by remember { mutableStateOf<Int?>(null) }
    var jsonMode by remember { mutableStateOf(false) }
    val ed = remember(folder) { folder?.let { Editor(ctx, it) } }
    val ei = evIdx

    BackHandler(enabled = ed != null) {
        if (jsonMode) jsonMode = false
        else if (ei != null) evIdx = null
        else { ed?.save(); folder = null }
    }

    if (ed == null) {
        Home(tick) { folder = it; evIdx = null; jsonMode = false }
    } else if (jsonMode) {
        JsonScreen(ed) { jsonMode = false }
    } else if (ei != null) {
        EventScreen(ed, ei) { evIdx = null }
    } else {
        EditorScreen(ed, onOpen = { evIdx = it }, onJson = { jsonMode = true }, onBack = { ed.save(); folder = null })
    }
}

// ======================= màn hình chính =======================

@Composable
fun PermRow(label: String, ok: Boolean, onClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text((if (ok) "✅ " else "⬜ ") + label, Modifier.weight(1f))
        if (!ok) OutlinedButton(onClick = onClick) { Text("Cấp quyền") }
    }
}

@Composable
fun Home(tick: Int, onEdit: (String) -> Unit) {
    val ctx = LocalContext.current
    val a11y = ClickService.instance != null
    val overlay = Settings.canDrawOverlays(ctx)
    val notif = Build.VERSION.SDK_INT < 33 ||
        ctx.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
    var scenarios by remember(tick) { mutableStateOf(Store.list(ctx)) }
    var sel by remember { mutableStateOf<String?>(null) }
    val chosen = sel ?: scenarios.firstOrNull()

    val capture = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { r ->
        val data = r.data
        if (r.resultCode == Activity.RESULT_OK && data != null && chosen != null) {
            val i = Intent(ctx, CaptureService::class.java)
                .putExtra("code", r.resultCode)
                .putExtra("data", data)
                .putExtra("folder", chosen)
            ctx.startForegroundService(i)
        }
    }
    val notifPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }

    val importer = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            Thread {
                val r = runCatching { Store.importZip(ctx, uri) }
                Handler(Looper.getMainLooper()).post {
                    r.onSuccess { n ->
                        scenarios = Store.list(ctx)
                        sel = n
                        Toast.makeText(ctx, "Đã nhập kịch bản: $n", Toast.LENGTH_LONG).show()
                    }.onFailure { e ->
                        Toast.makeText(ctx, "Nhập lỗi: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }
            }.start()
        }
    }
    val exporter = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri ->
        val n = chosen
        if (uri != null && n != null) {
            Thread {
                val r = runCatching { Store.exportZip(ctx, n, uri) }
                Handler(Looper.getMainLooper()).post {
                    r.onSuccess { Toast.makeText(ctx, "Đã xuất: $n", Toast.LENGTH_LONG).show() }
                        .onFailure { e -> Toast.makeText(ctx, "Xuất lỗi: ${e.message}", Toast.LENGTH_LONG).show() }
                }
            }.start()
        }
    }

    fun open(name: String) {
        try {
            Store.load(ctx, name)
            onEdit(name)
        } catch (e: Exception) {
            Toast.makeText(ctx, "File kịch bản lỗi: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("AutoTap", style = MaterialTheme.typography.headlineMedium)

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("1. Cấp quyền (một lần)", fontWeight = FontWeight.Bold)
                PermRow("Trợ năng: bật \"AutoTap\" (để bấm/vuốt)", a11y) {
                    ctx.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                }
                PermRow("Hiển thị trên ứng dụng khác (nút ▶/⏸)", overlay) {
                    ctx.startActivity(
                        Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:${ctx.packageName}")),
                    )
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    PermRow("Thông báo", notif) { notifPerm.launch(Manifest.permission.POST_NOTIFICATIONS) }
                }
            }
        }

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text("2. Chọn kịch bản", fontWeight = FontWeight.Bold)
                for (n in scenarios) {
                    Row(Modifier.fillMaxWidth().clickable { sel = n }, verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = n == chosen, onClick = { sel = n })
                        Text(n)
                    }
                }
                Row(Modifier.horizontalScroll(rememberScrollState())) {
                    TextButton(onClick = {
                        val n = Store.create(ctx)
                        scenarios = Store.list(ctx)
                        sel = n
                    }) { Text("＋ Kịch bản mới") }
                    TextButton(onClick = { importer.launch(arrayOf("*/*")) }) { Text("⬇ Nhập zip") }
                    TextButton(enabled = chosen != null, onClick = { exporter.launch("${chosen ?: "kich-ban"}.zip") }) {
                        Text("⬆ Xuất zip")
                    }
                }
            }
        }

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("3. Chạy", fontWeight = FontWeight.Bold)
                if (!Bus.running) {
                    Button(
                        enabled = chosen != null && a11y,
                        onClick = {
                            val mpm = ctx.getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
                            capture.launch(mpm.createScreenCaptureIntent())
                        },
                    ) { Text("Bắt đầu") }
                    Text("Sau khi bấm: mở game, rồi chạm nút ▶ nổi trên màn hình để chạy / ⏸ để tạm dừng.", style = MaterialTheme.typography.bodySmall)
                } else {
                    Button(onClick = {
                        ctx.startService(Intent(ctx, CaptureService::class.java).setAction(CaptureService.ACTION_STOP))
                    }) { Text("Dừng hẳn") }
                }
                OutlinedButton(enabled = chosen != null, onClick = { chosen?.let { open(it) } }) {
                    Text("Chỉnh sửa kịch bản")
                }
            }
        }

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp)) {
                Text("Nhật ký", fontWeight = FontWeight.Bold)
                Text(
                    Bus.log.takeLast(30).joinToString("\n").ifEmpty { "(trống)" },
                    style = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 11.sp),
                )
            }
        }
    }
}

// ======================= danh sách sự kiện =======================

@Composable
fun NumField(label: String, v: Int, modifier: Modifier = Modifier, neg: Boolean = false, onChange: (Int) -> Unit) {
    var t by remember(v) { mutableStateOf(v.toString()) }
    OutlinedTextField(
        value = t,
        onValueChange = { s -> t = s; s.toIntOrNull()?.let(onChange) },
        label = if (label.isEmpty()) null else ({ Text(label) }),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = if (neg) KeyboardType.Text else KeyboardType.Number),
        modifier = modifier,
    )
}

@Composable
fun Nums(label: String, v: List<Int>, onChange: (List<Int>) -> Unit) {
    Text(label, style = MaterialTheme.typography.labelMedium)
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        for (k in 0 until 4) {
            NumField("", v.getOrElse(k) { 0 }, Modifier.weight(1f)) { n ->
                val l = v.toMutableList()
                while (l.size < 4) l.add(0)
                l[k] = n
                onChange(l)
            }
        }
    }
}

@Composable
fun Choice(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        for (o in options) {
            FilterChip(selected = o == selected, onClick = { onSelect(o) }, label = { Text(o) })
        }
    }
}

@Composable
fun EditorScreen(ed: Editor, onOpen: (Int) -> Unit, onJson: () -> Unit, onBack: () -> Unit) {
    Scaffold(topBar = {
        TopAppBar(
            title = { Text(ed.folder) },
            navigationIcon = { TextButton(onClick = onBack) { Text("←") } },
            actions = { TextButton(onClick = onJson) { Text("JSON") } },
        )
    }) { pad ->
        LazyColumn(
            Modifier.padding(pad).padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Cài đặt chung (tự lưu)", fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            NumField("Rộng", ed.sc.screenWidth, Modifier.weight(1f)) { n -> ed.update { it.copy(screenWidth = n.coerceAtLeast(100)) } }
                            NumField("Cao", ed.sc.screenHeight, Modifier.weight(1f)) { n -> ed.update { it.copy(screenHeight = n.coerceAtLeast(100)) } }
                            NumField("Nghỉ (ms)", ed.sc.loopDelayMs, Modifier.weight(1f)) { n -> ed.update { it.copy(loopDelayMs = n.coerceAtLeast(0)) } }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Switch(checked = ed.sc.allMatches, onCheckedChange = { v -> ed.update { it.copy(allMatches = v) } })
                            Text("  Chạy mọi sự kiện thoả điều kiện trong mỗi lượt (tắt = chỉ sự kiện đầu tiên)", Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                        }
                        Text("Rộng/Cao là kích thước ảnh màn hình mà toạ độ và ảnh mẫu của kịch bản dựa vào.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            itemsIndexed(ed.sc.events) { i, ev ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Switch(checked = ev.enabled, onCheckedChange = { v -> ed.update { it.mapEvent(i) { e -> e.copy(enabled = v) } } })
                        Column(Modifier.weight(1f).clickable { onOpen(i) }.padding(horizontal = 8.dp)) {
                            Text("${i + 1}. ${ev.name}", fontWeight = FontWeight.Bold, maxLines = 1)
                            Text("${ev.conditions.size} điều kiện (${ev.op}) · ${ev.actions.size} hành động", style = MaterialTheme.typography.bodySmall)
                        }
                        TextButton(onClick = { ed.update { it.copy(events = it.events.moved(i, -1)) } }) { Text("▲") }
                        TextButton(onClick = { ed.update { it.copy(events = it.events.moved(i, 1)) } }) { Text("▼") }
                    }
                }
            }
            item {
                Button(onClick = {
                    ed.update { it.copy(events = it.events + Event(name = "Sự kiện mới")) }
                    onOpen(ed.sc.events.size - 1)
                }) { Text("＋ Thêm sự kiện") }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

// ======================= sửa một sự kiện =======================

@Composable
fun EventScreen(ed: Editor, idx: Int, onBack: () -> Unit) {
    val ctx = LocalContext.current
    val ev = ed.sc.events.getOrNull(idx) ?: return
    fun upd(f: (Event) -> Event) = ed.update { it.mapEvent(idx, f) }

    var pending by remember { mutableStateOf<Int?>(null) } // -1 = thêm mới, >=0 = đổi ảnh điều kiện đó
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        val p = pending
        pending = null
        if (uri != null && p != null) {
            val name = Store.importImage(ctx, ed.folder, uri)
            if (name == null) {
                Toast.makeText(ctx, "Không đọc được ảnh này", Toast.LENGTH_SHORT).show()
            } else {
                // Ảnh chụp ở độ phân giải thật của máy -> co về cỡ kịch bản
                val sc0 = (100.0 * maxOf(ed.sc.screenWidth, ed.sc.screenHeight) / Store.realMax(ctx))
                    .roundToInt().coerceIn(5, 400)
                if (p < 0) {
                    upd { e -> e.copy(conditions = e.conditions + Condition(name = "Ảnh mới", image = name, scale = sc0)) }
                } else {
                    upd { e -> e.copy(conditions = e.conditions.replaced(p, e.conditions[p].copy(image = name, scale = sc0))) }
                }
            }
        }
    }

    Scaffold(topBar = {
        TopAppBar(
            title = { Text(ev.name, maxLines = 1) },
            navigationIcon = { TextButton(onClick = onBack) { Text("←") } },
            actions = {
                TextButton(onClick = {
                    val e = CaptureService.engine
                    if (e == null) {
                        Toast.makeText(ctx, "Hãy bấm Bắt đầu ở màn hình chính trước.", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(ctx, "Chuyển sang game, kết quả hiện sau 5 giây…", Toast.LENGTH_LONG).show()
                        val app = ctx.applicationContext
                        Thread {
                            Thread.sleep(5000)
                            val lines = e.probe(ev)
                            lines.forEach { Bus.add("🔎 $it") }
                            Handler(Looper.getMainLooper()).post {
                                Toast.makeText(app, lines.joinToString("\n"), Toast.LENGTH_LONG).show()
                            }
                        }.start()
                    }
                }) { Text("Thử sau 5s") }
            },
        )
    }) { pad ->
        LazyColumn(
            Modifier.padding(pad).padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedTextField(
                            value = ev.name, onValueChange = { s -> upd { it.copy(name = s) } },
                            label = { Text("Tên sự kiện") }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Switch(checked = ev.enabled, onCheckedChange = { v -> upd { it.copy(enabled = v) } })
                            Text("  Bật")
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Switch(checked = ev.interrupts, onCheckedChange = { v -> upd { it.copy(interrupts = v) } })
                            Text("  Ưu tiên: ngắt sự kiện khác đang chạy")
                        }
                        if (ev.interrupts) {
                            Text(
                                "Khi sự kiện này đạt điều kiện lúc một sự kiện khác đang chạy (kể cả đang chờ), sự kiện kia dừng ngay và chuyển sang sự kiện này.",
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                        Text("Các điều kiện kết hợp bằng: AND = tất cả phải thoả, OR = chỉ cần một cái", style = MaterialTheme.typography.bodySmall)
                        Choice(listOf("AND", "OR"), ev.op) { o -> upd { it.copy(op = o) } }
                    }
                }
                Text("Điều kiện (ảnh cần thấy trên màn hình)", Modifier.padding(top = 8.dp), fontWeight = FontWeight.Bold)
            }
            itemsIndexed(ev.conditions) { i, c ->
                CondCard(
                    ed, c,
                    onChange = { n -> upd { e -> e.copy(conditions = e.conditions.replaced(i, n)) } },
                    onDelete = { upd { e -> e.copy(conditions = e.conditions.without(i)) } },
                    onPick = { pending = i; picker.launch("image/*") },
                )
            }
            item {
                Button(onClick = { pending = -1; picker.launch("image/*") }) { Text("＋ Thêm điều kiện từ ảnh ngoài") }
                Text("Hành động (làm theo thứ tự khi thoả điều kiện)", Modifier.padding(top = 8.dp), fontWeight = FontWeight.Bold)
            }
            itemsIndexed(ev.actions) { i, a ->
                ActionCard(
                    a, i,
                    onChange = { n -> upd { e -> e.copy(actions = e.actions.replaced(i, n)) } },
                    onMove = { d -> upd { e -> e.copy(actions = e.actions.moved(i, d)) } },
                    onDelete = { upd { e -> e.copy(actions = e.actions.without(i)) } },
                )
            }
            item {
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedButton(onClick = { upd { e -> e.copy(actions = e.actions + Action(type = "WAIT")) } }) { Text("＋ Chờ") }
                    OutlinedButton(onClick = { upd { e -> e.copy(actions = e.actions + Action(type = "CLICK")) } }) { Text("＋ Bấm") }
                    OutlinedButton(onClick = { upd { e -> e.copy(actions = e.actions + Action(type = "SWIPE", ms = 500)) } }) { Text("＋ Vuốt") }
                    OutlinedButton(onClick = { upd { e -> e.copy(actions = e.actions + Action(type = "INTENT")) } }) { Text("＋ Mở app") }
                }
                Spacer(Modifier.height(16.dp))
                OutlinedButton(onClick = {
                    ed.update { it.copy(events = it.events.without(idx)) }
                    onBack()
                }) { Text("Xoá sự kiện này") }
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun CondCard(ed: Editor, c: Condition, onChange: (Condition) -> Unit, onDelete: () -> Unit, onPick: () -> Unit) {
    val ctx = LocalContext.current
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val bmp = remember(c.image) {
                    BitmapFactory.decodeFile(Store.imageFile(ctx, ed.folder, c.image).path)?.asImageBitmap()
                }
                if (bmp != null) {
                    Image(bmp, null, Modifier.height(56.dp).widthIn(max = 140.dp).background(Color.Gray))
                } else {
                    Text("(thiếu ảnh ${c.image})")
                }
                Spacer(Modifier.weight(1f))
                TextButton(onClick = onPick) { Text("Đổi ảnh") }
                TextButton(onClick = onDelete) { Text("✕") }
            }
            OutlinedTextField(
                value = c.name, onValueChange = { onChange(c.copy(name = it)) },
                label = { Text("Tên") }, singleLine = true, modifier = Modifier.fillMaxWidth(),
            )
            Text("Cách tìm: EXACT = đúng vị trí gốc · IN_AREA = trong vùng tìm · WHOLE_SCREEN = cả màn hình", style = MaterialTheme.typography.bodySmall)
            Choice(Detect.values().map { it.name }, c.detect.name) { onChange(c.copy(detect = Detect.valueOf(it))) }
            Text("Ngưỡng khác biệt: ${c.threshold}%  (nhỏ = khắt khe, lớn = dễ dãi)", style = MaterialTheme.typography.labelMedium)
            Slider(
                value = c.threshold.toFloat(),
                onValueChange = { onChange(c.copy(threshold = it.roundToInt())) },
                valueRange = 0f..60f,
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(checked = c.expect, onCheckedChange = { onChange(c.copy(expect = it)) })
                Text(if (c.expect) "  Phải THẤY ảnh" else "  Phải KHÔNG thấy ảnh")
            }
            if (c.detect != Detect.WHOLE_SCREEN) {
                Nums("Vị trí ảnh gốc: trái, trên, phải, dưới", c.area) { onChange(c.copy(area = it)) }
            }
            if (c.detect == Detect.IN_AREA) {
                Nums("Vùng tìm: trái, trên, phải, dưới", c.search ?: c.area) { onChange(c.copy(search = it)) }
            }
            NumField("Tỉ lệ ảnh mẫu (%)", c.scale, Modifier.fillMaxWidth()) { onChange(c.copy(scale = it.coerceIn(5, 400))) }
        }
    }
}

@Composable
fun ActionCard(a: Action, i: Int, onChange: (Action) -> Unit, onMove: (Int) -> Unit, onDelete: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val title = when (a.type) {
                    "WAIT" -> "Chờ"; "CLICK" -> "Bấm"; "SWIPE" -> "Vuốt"; "INTENT" -> "Mở app"; else -> a.type
                }
                Text("${i + 1}. $title", Modifier.weight(1f), fontWeight = FontWeight.Bold)
                TextButton(onClick = { onMove(-1) }) { Text("▲") }
                TextButton(onClick = { onMove(1) }) { Text("▼") }
                TextButton(onClick = onDelete) { Text("✕") }
            }
            when (a.type) {
                "WAIT" -> NumField("Chờ (ms)", a.ms, Modifier.fillMaxWidth()) { onChange(a.copy(ms = it.coerceAtLeast(0))) }
                "CLICK" -> {
                    Choice(listOf("FIXED", "DETECTED"), a.on) { onChange(a.copy(on = it)) }
                    if (a.on == "DETECTED") {
                        NumField("Bấm vào điều kiện số (0 = đầu tiên, -1 = cái nào thấy)", a.cond, Modifier.fillMaxWidth(), neg = true) { onChange(a.copy(cond = it)) }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            NumField("x", a.x, Modifier.weight(1f)) { onChange(a.copy(x = it)) }
                            NumField("y", a.y, Modifier.weight(1f)) { onChange(a.copy(y = it)) }
                        }
                    }
                    NumField("Giữ ngón tay (ms)", a.holdMs, Modifier.fillMaxWidth()) { onChange(a.copy(holdMs = it.coerceAtLeast(1))) }
                }
                "SWIPE" -> {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        NumField("từ x", a.x, Modifier.weight(1f)) { onChange(a.copy(x = it)) }
                        NumField("từ y", a.y, Modifier.weight(1f)) { onChange(a.copy(y = it)) }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        NumField("đến x", a.x2, Modifier.weight(1f)) { onChange(a.copy(x2 = it)) }
                        NumField("đến y", a.y2, Modifier.weight(1f)) { onChange(a.copy(y2 = it)) }
                    }
                    NumField("Thời gian vuốt (ms)", a.ms, Modifier.fillMaxWidth()) { onChange(a.copy(ms = it.coerceAtLeast(1))) }
                }
                "INTENT" -> {
                    OutlinedTextField(
                        value = a.component, onValueChange = { onChange(a.copy(component = it)) },
                        label = { Text("gói/lớp, vd com.firsttouchgames.dls7/com.firsttouchgames.dls7.MainActivity") },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    NumField("flags (0 = mặc định)", a.flags, Modifier.fillMaxWidth()) { onChange(a.copy(flags = it)) }
                }
            }
        }
    }
}

// ======================= sửa JSON thô =======================

@Composable
fun JsonScreen(ed: Editor, onBack: () -> Unit) {
    val ctx = LocalContext.current
    var text by remember { mutableStateOf(Json.toJson(ed.sc)) }
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("JSON · ${ed.folder}") },
            navigationIcon = { TextButton(onClick = onBack) { Text("←") } },
            actions = {
                TextButton(onClick = {
                    try {
                        val parsed = Json.parse(text)
                        ed.update { parsed }
                        ed.save()
                        Toast.makeText(ctx, "Đã áp dụng", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        Toast.makeText(ctx, "JSON lỗi: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }) { Text("Áp dụng") }
            },
        )
    }) { pad ->
        OutlinedTextField(
            value = text, onValueChange = { text = it },
            modifier = Modifier.padding(pad).fillMaxSize().padding(8.dp),
            textStyle = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 12.sp),
        )
    }
}
