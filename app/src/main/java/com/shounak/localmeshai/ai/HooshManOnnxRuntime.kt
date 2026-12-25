package com.shounak.localmeshai.ai

import ai.onnxruntime.OrtEnvironment
import android.util.Log

/**
 * Centralizes ONNX Runtime startup and disables optional telemetry before any model session is
 * created. The manifest removes the 1DS TelemetryInitializer provider so telemetry cannot be
 * started implicitly during Android process creation.
 */
internal object HooshManOnnxRuntime {
    @Volatile
    private var cachedEnvironment: OrtEnvironment? = null

    fun environment(): OrtEnvironment {
        cachedEnvironment?.let { return it }
        return synchronized(this) {
            cachedEnvironment ?: OrtEnvironment.getEnvironment().also { env ->
                try {
                    env.setTelemetry(false)
                } catch (failure: Throwable) {
                    // Keep local inference available, but make a failed privacy control visible.
                    Log.e(TAG, "Could not disable ONNX Runtime telemetry", failure)
                }
                cachedEnvironment = env
            }
        }
    }

    private const val TAG = "HooshManOnnxRuntime"
}
