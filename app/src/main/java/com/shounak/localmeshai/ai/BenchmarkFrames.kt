package com.shounak.localmeshai.ai

import android.view.Choreographer
import android.util.Log
import kotlinx.coroutines.*
import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.CoroutineContext
import java.util.Collections

internal class BenchmarkFrames : AbstractCoroutineContextElement(Key), Choreographer.FrameCallback {
    companion object Key : CoroutineContext.Key<BenchmarkFrames> {
        suspend fun <T> measure(block: suspend () -> T): T {
            if (currentCoroutineContext()[Key] != null) return block()
            val monitor = BenchmarkFrames()
            withContext(Dispatchers.Main) { Choreographer.getInstance().postFrameCallback(monitor) }
            try { return withContext(monitor) { block() } }
            finally { withContext(NonCancellable + Dispatchers.Main) { Choreographer.getInstance().removeFrameCallback(monitor) } }
        }
    }
    val cpu: MutableList<Double> = Collections.synchronizedList(mutableListOf())
    val gpu: MutableList<Double> = Collections.synchronizedList(mutableListOf())
    @Volatile private var gpuPhase = false
    private var last = 0L
    @Volatile private var maxGapMs = 0.0
    @Volatile private var gapsOver100Ms = 0
    @Volatile private var gapsOver500Ms = 0
    @Volatile private var gapsOver1000Ms = 0
    fun phase(name: String) { if (name.contains("Vulkan") || name.contains("GPU")) gpuPhase = true }
    override fun doFrame(time: Long) {
        if (last != 0L) {
            val gapMs = (time - last) / 1e6
            val list = if (gpuPhase) gpu else cpu
            synchronized(list) { if (list.size < 100_000) list.add(gapMs) }
            if (gapMs > maxGapMs) maxGapMs = gapMs
            if (gapMs >= 100.0) gapsOver100Ms++
            if (gapMs >= 500.0) gapsOver500Ms++
            if (gapMs >= 1_000.0) {
                gapsOver1000Ms++
                Log.w("Qwen35UiFreeze", "Choreographer frame gap=${gapMs.toLong()}ms phase=${if (gpuPhase) "GPU" else "CPU"} mainThread=${Thread.currentThread().name} countOver1s=$gapsOver1000Ms")
            }
        }
        last = time
        Choreographer.getInstance().postFrameCallback(this)
    }
    fun measured() = cpu.isNotEmpty()
    fun maxGapMs() = maxGapMs
    fun gapCounts() = Triple(gapsOver100Ms, gapsOver500Ms, gapsOver1000Ms)
}
