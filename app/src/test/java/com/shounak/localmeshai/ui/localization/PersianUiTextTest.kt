package com.shounak.localmeshai.ui.localization

import org.junit.Assert.assertEquals
import org.junit.Test

class PersianUiTextTest {
    @Test
    fun translatesCommonSettingsAndChatLabelsForPersianLocale() {
        assertEquals("تنظیمات", PersianUiText.translate("Settings", "fa"))
        assertEquals("گفت‌وگوهای اخیر", PersianUiText.translate("RECENT CHATS", "fa-IR"))
        assertEquals("هوش من", PersianUiText.translate("HooshMan", "fa"))
    }

    @Test
    fun translatesDynamicCountsAndUpdateMessages() {
        assertEquals("4 نویسه", PersianUiText.translate("4 chars", "fa"))
        assertEquals("3 فعال", PersianUiText.translate("3 active", "fa"))
        assertEquals("نسخهٔ جدید موجود است: 7.0.10", PersianUiText.translate("Update Available: v7.0.10", "fa"))
    }

    @Test
    fun translatesAdditionalSettingsAndAttachmentLabels() {
        assertEquals("مدل‌ها و ارتباطات", PersianUiText.translate("MODELS AND CONNECTIONS", "fa"))
        assertEquals("دوربین", PersianUiText.translate("Camera", "fa"))
        assertEquals("فایل صوتی", PersianUiText.translate("Audio file", "fa"))
        assertEquals("گفت‌وگو حذف شود؟", PersianUiText.translate("Delete chat?", "fa"))
        assertEquals("HTTPS", PersianUiText.translate("HTTPS", "fa"))
    }

    @Test
    fun leavesEnglishAndUnknownTechnicalIdentifiersUnchanged() {
        assertEquals("Settings", PersianUiText.translate("Settings", "en"))
        assertEquals("Qwen3.5-0.8B-Persian-Agent-Q8_0.gguf", PersianUiText.translate("Qwen3.5-0.8B-Persian-Agent-Q8_0.gguf", "fa"))
    }
}
