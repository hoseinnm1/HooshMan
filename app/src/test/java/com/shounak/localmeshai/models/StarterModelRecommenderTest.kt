package com.shounak.localmeshai.models

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Test

class StarterModelRecommenderTest {

    @Test
    fun capableDeviceSelectsMultilingualQwen35PrimaryForAnyLanguage() {
        listOf("fa", "ar", "en").forEach { language ->
            val rec = StarterModelRecommender.recommend(
                totalRamGb = 8.0,
                availableRamMb = 3_800L,
                preferredLanguage = language,
                availableStorageMb = 5_000L
            )
            assertNotNull(rec)
            assertEquals("qwen35_multilingual_2b_q4_gguf", rec!!.model.id)
            assertFalse(rec.model.requiresHuggingFaceToken)
            assertEquals(
                "a8b50de00b780c0f3c16f07cb041a1ecd678b6e22fd8cde91e57fe4b5031523b",
                rec.model.sha256
            )
        }
    }

    @Test
    fun moderateDeviceKeepsPersianModelAsTemporaryFallback() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 6.0,
            availableRamMb = 2_200L,
            preferredLanguage = "ar",
            availableStorageMb = 2_000L
        )
        assertNotNull(rec)
        assertEquals("qwen35_persian_agent_q4_gguf", rec!!.model.id)
    }

    @Test
    fun lowMemoryDeviceUsesSmallFallbackInsteadOfTryingTwoBillionModel() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 4.0,
            availableRamMb = 1_200L,
            preferredLanguage = "en",
            availableStorageMb = 700L
        )
        assertNotNull(rec)
        assertEquals("qwen25_05b_gguf", rec!!.model.id)
    }

    @Test
    fun multilingualPrimaryIsNotSelectedWithoutEnoughStorage() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 8.0,
            availableRamMb = 3_800L,
            preferredLanguage = "fa",
            availableStorageMb = 1_000L
        )
        assertNotNull(rec)
        assertEquals("qwen35_persian_agent_q4_gguf", rec!!.model.id)
    }
}
