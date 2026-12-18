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
 * HooshMan uses one curated local text model: Qwen3.5 0.8B Persian Agent Q8_0.
 * This recommends it but leaves final loading safety checks to the model runtime.
 */
object StarterModelRecommender {
    private const val PRIMARY_MODEL_ID = "qwen35_persian_agent_q8_gguf"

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
            availableStorageMb = availableStorageMb
        )
    }

    @Suppress("UNUSED_PARAMETER")
    fun recommend(
        totalRamGb: Double,
        availableRamMb: Long,
        catalog: List<ModelInfo> = ModelCatalog.defaultModels,
        preferredLanguage: String = Locale.getDefault().language,
        availableStorageMb: Long = Long.MAX_VALUE
    ): StarterModelRecommendation? {
        val model = catalog.firstOrNull { it.id == PRIMARY_MODEL_ID } ?: return null
        if (model.isFuturePlaceholder || model.url.isNullOrBlank() ||
            model.status == ModelStatus.Blocked ||
            model.status == ModelStatus.NeedsConversion ||
            model.status == ModelStatus.ComingSoon
        ) return null

        val hasRecommendedHeadroom =
            totalRamGb >= 8.0 &&
            availableRamMb >= 2_400L &&
            availableStorageMb >= 1_300L

        val reason = if (hasRecommendedHeadroom) {
            "Primary Persian chat and tool-calling model: Qwen3.5 0.8B Persian Agent Q8_0. Device meets the recommended RAM and storage headroom."
        } else {
            "Primary Persian chat and tool-calling model: Qwen3.5 0.8B Persian Agent Q8_0. Device is below the model's recommended 8 GB RAM, 2.4 GB free RAM, or 1.3 GB free storage target; review the load-safety warning before starting."
        }

        val availGb = availableRamMb / 1024.0
        val ramSummary = String.format(
            Locale.US,
            "%.1f GiB RAM · %.1f GiB free",
            totalRamGb,
            availGb
        )
        return StarterModelRecommendation(
            model = model,
            reason = reason,
            ramSummary = ramSummary
        )
    }
}
