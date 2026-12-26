package com.shounak.localmeshai.ai

import android.app.ActivityManager
import android.content.Context
import android.os.Debug
import android.os.Process
import android.os.SystemClock
import java.io.File
import java.util.Locale

/** Best-effort, app-private GGUF diagnostic journal. Never touches model artifacts. */
internal object Qwen35PerformanceDiagnostics {
    private const val FILE_NAME = "qwen35_ui_freeze.txt"
    private val lock = Any()

    fun mark(context: Context?, phase: String, detail: String = "") = record(context, phase, null, detail)

    fun begin(context: Context?, phase: String, detail: String = ""): Long {
        val start = SystemClock.elapsedRealtimeNanos()
        record(context, "${phase}_START", null, detail)
        return start
    }

    fun end(context: Context?, phase: String, startNanos: Long, detail: String = "") {
        val durationMs = (SystemClock.elapsedRealtimeNanos() - startNanos).coerceAtLeast(0L) / 1_000_000.0
        record(context, "${phase}_END", durationMs, detail)
    }

    private fun record(context: Context?, phase: String, durationMs: Double?, detail: String) {
        val app = context?.applicationContext ?: return
        try {
            val am = app.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
            val mem = ActivityManager.MemoryInfo().also { am?.getMemoryInfo(it) }
            val pss = Debug.MemoryInfo().also { Debug.getMemoryInfo(it) }
            val threads = runCatching {
                File("/proc/self/status").useLines { lines ->
                    lines.firstOrNull { it.startsWith("Threads:") }?.substringAfter(":")?.trim()
                }
            }.getOrNull() ?: "unknown"
            val cpu = runCatching {
                File("/proc/stat").useLines { lines ->
                    lines.filter { it.matches(Regex("cpu[0-9]+\\s+.*")) }
                        .joinToString(";") { line ->
                            line.substringBefore(" ") + ":" +
                                line.substringAfter(" ").trim().split(Regex("\\s+")).take(4).joinToString(",")
                        }
                }
            }.getOrNull() ?: "unavailable"
            val t = Thread.currentThread()
            val duration = durationMs?.let { String.format(Locale.US, "%.3f", it) } ?: "-"
            val safeDetail = detail.replace(Regex("\\s+"), "_").take(240)
            val line = "elapsedNs=${SystemClock.elapsedRealtimeNanos()} phase=$phase durationMs=$duration thread=${t.name} threadId=${t.id} isMain=${t.name == "main"} pid=${Process.myPid()} nativeThreads=$threads availRamMb=${mem.availMem / 1_048_576L} lowRam=${mem.lowMemory} javaHeapMb=${Runtime.getRuntime().totalMemory() / 1_048_576L} javaFreeMb=${Runtime.getRuntime().freeMemory() / 1_048_576L} totalPssMb=${pss.totalPss / 1024} cpuTicks=${cpu.replace(' ', '_')} detail=$safeDetail\n"
            synchronized(lock) {
                val dir = app.getExternalFilesDir("diagnostics") ?: File(app.filesDir, "diagnostics")
                if (!dir.exists()) dir.mkdirs()
                File(dir, FILE_NAME).appendText(line)
            }
        } catch (_: Throwable) {
            // Diagnostics must never interfere with inference.
        }
    }
}
