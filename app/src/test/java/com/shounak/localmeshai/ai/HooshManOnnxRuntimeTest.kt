package com.shounak.localmeshai.ai

import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class HooshManOnnxRuntimeTest {
    @Test
    fun environmentIsReturnedOnlyAfterTelemetryDisableSucceeds() {
        val environment = Any()
        var telemetryDisabled = false

        val result = HooshManOnnxRuntime.requireTelemetryDisabled(environment) {
            telemetryDisabled = true
        }

        assertTrue(telemetryDisabled)
        assertSame(environment, result)
    }

    @Test
    fun telemetryDisableFailureFailsClosedBeforeSessionCanBeCreated() {
        val environment = Any()
        val failure = IllegalStateException("simulated telemetry opt-out failure")
        var sessionCreated = false

        val thrown = runCatching {
            val safeEnvironment = HooshManOnnxRuntime.requireTelemetryDisabled(environment) {
                throw failure
            }
            // Production callers can reach session creation only after environment() returns.
            safeEnvironment.also { sessionCreated = true }
        }.exceptionOrNull()

        assertTrue(thrown is IllegalStateException)
        assertSame(failure, thrown?.cause)
        assertFalse(sessionCreated)
    }
}
