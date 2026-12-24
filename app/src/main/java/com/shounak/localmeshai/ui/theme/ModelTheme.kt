package com.shounak.localmeshai.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Keeps model surfaces visually consistent with HooshMan's graphite identity.
 * Model identity is communicated by names and metadata, not competing accent colors.
 */
object ModelTheme {
    private val modelAccent = Color(0xFFD0D5DA)

    fun getAccentColor(modelId: String?, modelName: String? = null): Color {
        // Keep parameters for source compatibility with existing model UI call sites.
        return modelAccent
    }
}
