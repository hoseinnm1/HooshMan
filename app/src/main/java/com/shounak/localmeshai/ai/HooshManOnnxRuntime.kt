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
            cachedEnvironment ?: requireTelemetryDisabled(OrtEnvironment.getEnvironment()) { env ->
                env.setTelemetry(false)
            }.also { env ->
                cachedEnvironment = env
            }
        }
    }

    /**
     * A model session must never be created unless telemetry opt-out completed successfully.
     * Kept generic so the fail-closed contract can be tested without loading native ONNX code.
     */
    internal fun <T : Any> requireTelemetryDisabled(
        environment: T,
        disableTelemetry: (T) -> Unit
    ): T {
        try {
            disableTelemetry(environment)
        } catch (failure: Throwable) {
            Log.e(TAG, "Could not disable ONNX Runtime telemetry; refusing model session creation", failure)
            throw IllegalStateException(
                "ONNX Runtime telemetry could not be disabled; model session creation is blocked",
                failure
            )
        }
        return environment
    }

    private const val TAG = "HooshManOnnxRuntime"
}
