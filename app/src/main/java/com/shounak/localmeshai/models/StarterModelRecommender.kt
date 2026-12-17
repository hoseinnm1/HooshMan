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
 * Selects a zero-token starter model using available RAM, free storage, and
 * the device locale. Runtime backend selection and final load safety checks
 * remain the responsibility of the model runtime.
 */
object StarterModelRecommender {

    fun recommendForDevice(
        context: Context,
        catalog: List<ModelInfo> = ModelCatalog.defaultModels
    ): StarterModelRecommendation? {
        val ramInfo = DeviceUtils.getRamMemoryInfo(context)
        val availableStorageMb = runCatching {
            StatFs(context.filesDir.path).availableBytes / (1024L * 1024L)
        }.getOrDefault(Long.MAX_VALUE)
        return recommend(
            totalRamGb = ramInfo.totalGb,
            availableRamMb = ramInfo.availableBytes / (1024L * 1024L),
            catalog = catalog,
            preferredLanguage = Locale.getDefault().language,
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

        val isPersian = preferredLanguage.startsWith("fa", ignoreCase = true)
        val preferredIds: List<String>
        val reason: String
        when {
            isPersian &&
                totalRamGb >= 8.0 &&
                availableRamMb >= 2_400L &&
                availableStorageMb >= 1_300L -> {
                preferredIds = listOf(
                    "qwen35_persian_agent_q8_gguf",
                    "qwen35_persian_agent_q4_gguf",
                    "llama32_1b_gguf",
                    "smollm2_360m_gguf"
                )
                reason = "Persian-first Qwen3.5 0.8B Q8_0 (812 MB); conservative RAM and storage headroom for high-memory Android phones."
            }
            isPersian &&
                totalRamGb >= 6.0 &&
                availableRamMb >= 1_800L &&
                availableStorageMb >= 900L -> {
                preferredIds = listOf(
                    "qwen35_persian_agent_q4_gguf",
                    "smollm2_360m_gguf",
                    "smollm2_135m_gguf"
                )
                reason = "Persian-first Qwen3.5 0.8B Q4_K_M (533 MB); smaller download with conservative RAM headroom."
            }
            totalRamGb < 4.5 || availableRamMb < 1_400L -> {
                preferredIds = listOf("smollm2_135m_gguf", "smollm2_360m_gguf", "qwen25_05b_gguf")
                reason = "Ultra-lightweight (~101 MB) for smooth offline speed on low-memory Android devices."
            }
            totalRamGb < 6.5 || availableRamMb < 2_400L -> {
                preferredIds = listOf("smollm2_360m_gguf", "qwen25_05b_gguf", "smollm2_135m_gguf")
                reason = "Compact (~258 MB) with fast replies and generous headroom on mid-range phones."
            }
            else -> {
                preferredIds = listOf("llama32_1b_gguf", "qwen25_05b_gguf", "smollm2_360m_gguf")
                reason = "Fast 1B starter model (SHA-256 verified) tuned for 8 GB+ phones."
            }
        }

        val chosen = preferredIds.firstNotNullOfOrNull { id ->
            candidates.firstOrNull { it.id == id }
        } ?: candidates.minByOrNull { it.expectedFileSizeBytes.takeIf { size -> size > 0L } ?: Long.MAX_VALUE }
            ?: return null

        val availGb = availableRamMb / 1024.0
        val ramSummary = String.format(Locale.US, "%.1f GiB RAM · %.1f GiB free", totalRamGb, availGb)
        return StarterModelRecommendation(
            model = chosen,
            reason = reason,
            ramSummary = ramSummary
        )
    }
}
