package app.autotap.core

import org.json.JSONArray
import org.json.JSONObject

enum class Detect { EXACT, IN_AREA, WHOLE_SCREEN }

data class Condition(
    val name: String = "Condition",
    val image: String = "",
    val detect: Detect = Detect.WHOLE_SCREEN,
    val threshold: Int = 15,
    /** Co/giãn ảnh mẫu (%) trước khi so khớp. Ảnh chụp ở độ phân giải khác kịch bản thì chỉnh số này. */
    val scale: Int = 100,
    val expect: Boolean = true,
    val area: List<Int> = listOf(0, 0, 0, 0),
    val search: List<Int>? = null,
)

/** type: WAIT | CLICK | SWIPE | INTENT */
data class Action(
    val type: String = "WAIT",
    val name: String = "",
    val ms: Int = 500,
    val x: Int = 0,
    val y: Int = 0,
    val x2: Int = 0,
    val y2: Int = 0,
    val holdMs: Int = 100,
    val on: String = "FIXED",
    val cond: Int = -1,
    val component: String = "",
    val flags: Int = 0,
)

data class Event(
    val name: String = "Event",
    val enabled: Boolean = true,
    val interrupts: Boolean = false,
    val op: String = "AND",
    val conditions: List<Condition> = emptyList(),
    val actions: List<Action> = emptyList(),
)

data class Scenario(
    val name: String,
    val screenWidth: Int = 960,
    val screenHeight: Int = 540,
    val loopDelayMs: Int = 100,
    val allMatches: Boolean = true,
    val events: List<Event> = emptyList(),
)

object Json {
    private fun JSONArray.ints(): List<Int> {
        val l = ArrayList<Int>()
        for (i in 0 until length()) l.add(getInt(i))
        while (l.size < 4) l.add(0)
        return l
    }

    private fun <T> JSONArray?.objs(f: (JSONObject) -> T): List<T> {
        if (this == null) return emptyList()
        val l = ArrayList<T>()
        for (i in 0 until length()) l.add(f(getJSONObject(i)))
        return l
    }

    private fun list(v: List<Int>) = JSONArray().also { a -> v.forEach { a.put(it) } }

    fun parse(text: String): Scenario {
        val o = JSONObject(text)
        return Scenario(
            name = o.optString("name", "Scenario"),
            screenWidth = o.optInt("screenWidth", 960),
            screenHeight = o.optInt("screenHeight", 540),
            loopDelayMs = o.optInt("loopDelayMs", 100),
            allMatches = o.optBoolean("allMatches", true),
            events = o.optJSONArray("events").objs { e ->
                Event(
                    name = e.optString("name", "Event"),
                    enabled = e.optBoolean("enabled", true),
                    interrupts = e.optBoolean("interrupts", false),
                    op = e.optString("op", "AND").uppercase(),
                    conditions = e.optJSONArray("conditions").objs { c ->
                        Condition(
                            name = c.optString("name", "Condition"),
                            image = c.optString("image", ""),
                            detect = runCatching { Detect.valueOf(c.optString("detect", "WHOLE_SCREEN")) }
                                .getOrDefault(Detect.WHOLE_SCREEN),
                            threshold = c.optInt("threshold", 15),
                            scale = c.optInt("scale", 100),
                            expect = c.optBoolean("expect", true),
                            area = c.optJSONArray("area")?.ints() ?: listOf(0, 0, 0, 0),
                            search = c.optJSONArray("search")?.ints(),
                        )
                    },
                    actions = e.optJSONArray("actions").objs { a ->
                        Action(
                            type = a.optString("type", "WAIT").uppercase(),
                            name = a.optString("name", ""),
                            ms = a.optInt("ms", 500),
                            x = a.optInt("x", 0), y = a.optInt("y", 0),
                            x2 = a.optInt("x2", 0), y2 = a.optInt("y2", 0),
                            holdMs = a.optInt("holdMs", 100),
                            on = a.optString("on", "FIXED").uppercase(),
                            cond = a.optInt("cond", -1),
                            component = a.optString("component", ""),
                            flags = a.optInt("flags", 0),
                        )
                    },
                )
            },
        )
    }

    fun toJson(s: Scenario): String {
        val o = JSONObject()
        o.put("name", s.name)
        o.put("screenWidth", s.screenWidth)
        o.put("screenHeight", s.screenHeight)
        o.put("loopDelayMs", s.loopDelayMs)
        o.put("allMatches", s.allMatches)
        val evs = JSONArray()
        for (e in s.events) {
            val eo = JSONObject()
            eo.put("name", e.name)
            eo.put("enabled", e.enabled)
            if (e.interrupts) eo.put("interrupts", true)
            eo.put("op", e.op)
            val cs = JSONArray()
            for (c in e.conditions) {
                val co = JSONObject()
                co.put("name", c.name)
                co.put("image", c.image)
                co.put("detect", c.detect.name)
                co.put("threshold", c.threshold)
                if (c.scale != 100) co.put("scale", c.scale)
                co.put("expect", c.expect)
                co.put("area", list(c.area))
                if (c.search != null) co.put("search", list(c.search))
                cs.put(co)
            }
            eo.put("conditions", cs)
            val acts = JSONArray()
            for (a in e.actions) {
                val ao = JSONObject()
                ao.put("type", a.type)
                if (a.name.isNotEmpty()) ao.put("name", a.name)
                when (a.type) {
                    "WAIT" -> ao.put("ms", a.ms)
                    "CLICK" -> {
                        if (a.on == "DETECTED") { ao.put("on", "DETECTED"); ao.put("cond", a.cond) }
                        else { ao.put("x", a.x); ao.put("y", a.y) }
                        ao.put("holdMs", a.holdMs)
                    }
                    "SWIPE" -> {
                        ao.put("x", a.x); ao.put("y", a.y); ao.put("x2", a.x2); ao.put("y2", a.y2)
                        ao.put("ms", a.ms)
                    }
                    "INTENT" -> { ao.put("component", a.component); ao.put("flags", a.flags) }
                }
                acts.put(ao)
            }
            eo.put("actions", acts)
            evs.put(eo)
        }
        o.put("events", evs)
        return o.toString(1)
    }
}
