package com.shounak.localmeshai.models

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Test

class StarterModelRecommenderTest {

    @Test
    fun lowRamDeviceSelectsUltraLightStarterModelWithoutToken() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 4.0,
            availableRamMb = 1_200L,
            preferredLanguage = "en"
        )
        assertNotNull(rec)
        assertEquals("smollm2_135m_gguf", rec!!.model.id)
        assertFalse(rec.model.requiresHuggingFaceToken)
    }

    @Test
    fun midRamEnglishDeviceSelectsCompactStarterModel() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 6.0,
            availableRamMb = 2_200L,
            preferredLanguage = "en"
        )
        assertNotNull(rec)
        assertEquals("smollm2_360m_gguf", rec!!.model.id)
        assertFalse(rec.model.requiresHuggingFaceToken)
    }

    @Test
    fun eightGbEnglishDeviceSelectsShaVerifiedOneBillionStarterModel() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 8.0,
            availableRamMb = 3_800L,
            preferredLanguage = "en"
        )
        assertNotNull(rec)
        assertEquals("llama32_1b_gguf", rec!!.model.id)
        assertFalse(rec.model.requiresHuggingFaceToken)
        assertFalse(rec.model.sha256.isNullOrBlank())
    }

    @Test
    fun sixGbPersianDeviceSelectsQ4PersianModelWhenStorageAllows() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 6.0,
            availableRamMb = 2_200L,
            preferredLanguage = "fa-IR",
            availableStorageMb = 2_000L
        )
        assertNotNull(rec)
        assertEquals("qwen35_persian_agent_q4_gguf", rec!!.model.id)
        assertFalse(rec.model.requiresHuggingFaceToken)
    }

    @Test
    fun eightGbPersianDeviceSelectsQ8PersianModelWhenStorageAllows() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 8.0,
            availableRamMb = 3_800L,
            preferredLanguage = "fa",
            availableStorageMb = 5_000L
        )
        assertNotNull(rec)
        assertEquals("qwen35_persian_agent_q8_gguf", rec!!.model.id)
        assertFalse(rec.model.requiresHuggingFaceToken)
        assertFalse(rec.model.sha256.isNullOrBlank())
    }

    @Test
    fun persianDeviceWithInsufficientFreeStorageFallsBackToCompactModel() {
        val rec = StarterModelRecommender.recommend(
            totalRamGb = 6.0,
            availableRamMb = 2_200L,
            preferredLanguage = "fa",
            availableStorageMb = 700L
        )
        assertNotNull(rec)
        assertEquals("smollm2_360m_gguf", rec!!.model.id)
    }
}
