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

        val isPersian = preferredLanguage.lowercase(Locale.ROOT).startsWith("fa")
        val preferredIds = if (isPersian) {
            when {
                totalRamGb >= 8.0 && availableRamMb >= 2_400L && availableStorageMb >= 1_300L ->
                    listOf("qwen35_persian_agent_q8_gguf", "qwen35_persian_agent_q4_gguf", "smollm2_360m_gguf")
                totalRamGb >= 6.0 && availableRamMb >= 1_800L && availableStorageMb >= 900L ->
                    listOf("qwen35_persian_agent_q4_gguf", "smollm2_360m_gguf", "smollm2_135m_gguf")
                else -> listOf("smollm2_360m_gguf", "smollm2_135m_gguf", "qwen25_05b_gguf")
            }
        } else {
            when {
                totalRamGb < 4.5 || availableRamMb < 1_400L ->
                    listOf("smollm2_135m_gguf", "smollm2_360m_gguf", "qwen25_05b_gguf")
                totalRamGb < 6.5 || availableRamMb < 2_400L ->
                    listOf("smollm2_360m_gguf", "qwen25_05b_gguf", "smollm2_135m_gguf")
                else ->
                    listOf("llama32_1b_gguf", "qwen25_05b_gguf", "smollm2_360m_gguf")
            }
        }

        val chosen = preferredIds.firstNotNullOfOrNull { id ->
            candidates.firstOrNull { it.id == id }
        } ?: candidates.minByOrNull {
            it.expectedFileSizeBytes.takeIf { size -> size > 0L } ?: Long.MAX_VALUE
        } ?: return null

        val reason = when (chosen.id) {
            "qwen35_persian_agent_q8_gguf" ->
                "Persian Qwen3.5 Q8_0 selected: device meets the recommended RAM and storage headroom. Runtime safety checks still apply."
            "qwen35_persian_agent_q4_gguf" ->
                "Persian Qwen3.5 Q4_K_M selected as the lower-memory Persian option. Runtime safety checks still apply."
            else ->
                "A compact starter model was selected because the device does not meet the Persian Qwen memory/storage recommendation or the preferred model is unavailable."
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
