package com.shounak.localmeshai.models

import android.content.Context
import android.os.StatFs
import com.shounak.localmeshai.utils.DeviceUtils
import java.util.Locale

data class StarterModelRecommendation(
    val model: ModelInfo,
    val reason: String,
    val ramSummary: String
)

/**
 * Recommends a starter model without removing any catalog entries.
 * Final loading is always subject to the runtime's independent safety checks.
 */
object StarterModelRecommender {
    fun recommendForDevice(
        context: Context,
        catalog: List<ModelInfo> = ModelCatalog.defaultModels
    ): StarterModelRecommendation? {
        val ramInfo = DeviceUtils.getRamMemoryInfo(context)
        val availableStorageMb = runCatching {
            StatFs(context.filesDir.path).availableBytes / (1024L * 1024L)
        }.getOrDefault(0L)
        return recommend(
            totalRamGb = ramInfo.totalGb,
            availableRamMb = ramInfo.availableBytes / (1024L * 1024L),
            catalog = catalog,
            availableStorageMb = availableStorageMb
        )
    }

    fun recommend(
        totalRamGb: Double,
        availableRamMb: Long,
        catalog: List<ModelInfo> = ModelCatalog.defaultModels,
        preferredLanguage: String = Locale.getDefault().language,
        availableStorageMb: Long = Long.MAX_VALUE
    ): StarterModelRecommendation? {
        val candidates = catalog.filter { model ->
            !model.isFuturePlaceholder &&
                !model.requiresHuggingFaceToken &&
                !model.url.isNullOrBlank() &&
                model.type == ModelType.Text &&
                model.status != ModelStatus.Blocked &&
                model.status != ModelStatus.NeedsConversion &&
                model.status != ModelStatus.ComingSoon
        }
        if (candidates.isEmpty()) return null

        // Keep the on-device assistant lineup intentionally small:
        // Qwen3.5-2B is the multilingual primary; the Persian 0.8B model is a temporary low-memory fallback.
        val preferredIds = when {
            totalRamGb >= 8.0 && availableRamMb >= 2_500L && availableStorageMb >= 1_600L ->
                listOf("qwen35_multilingual_2b_q4_gguf", "qwen35_persian_agent_q4_gguf")
            totalRamGb >= 6.0 && availableRamMb >= 1_800L && availableStorageMb >= 900L ->
                listOf("qwen35_persian_agent_q4_gguf")
            else ->
                listOf("qwen25_05b_gguf", "smollm2_360m_gguf", "smollm2_135m_gguf")
        }

        val chosen = preferredIds.firstNotNullOfOrNull { id ->
            candidates.firstOrNull { it.id == id }
        } ?: return null

        val reason = when (chosen.id) {
            "qwen35_multilingual_2b_q4_gguf" ->
                "Qwen3.5-2B multilingual assistant selected: device has sufficient free RAM and storage. Runtime safety checks still apply."
            "qwen35_persian_agent_q4_gguf" ->
                "Qwen3.5 Persian 0.8B retained as a low-memory fallback until the multilingual primary is safe to load."
            else ->
                "A compact fallback was selected because the device does not currently have enough free memory or storage for either Qwen3.5 assistant."
        }
        val ramSummary = String.format(
            Locale.US,
            "%.1f GiB RAM · %.1f GiB free",
            totalRamGb,
            availableRamMb / 1024.0
        )
        return StarterModelRecommendation(chosen, reason, ramSummary)
    }
}
