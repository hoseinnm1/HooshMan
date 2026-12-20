package com.shounak.localmeshai.utils

import com.shounak.localmeshai.features.FeatureTestPreferences
import com.shounak.localmeshai.models.state.McpConfigCodec
import com.shounak.localmeshai.models.state.McpEndpointConfig
import org.junit.Assert.*
import org.junit.Test

class EncryptedSettingsSecretStoreTest {
    @Test
    fun legacyCredentialsMigrateToCiphertextAndSurviveRestart() {
        val legacy = mapOf(
            "brave_api_key" to "brave-secret",
            "tavily_api_key" to "tavily-secret",
            "local_api_bearer_token" to "local-secret",
            "mcp_endpoints_json" to """[{"id":"notes","name":"Notes","url":"https://mcp.example.test","enabled":true,"transport":"AUTO","bearerToken":"mcp-secret"}]"""
        )
        val prefs = FeatureTestPreferences(legacy)
        val store = EncryptedSettingsSecretStore(prefs, TestTokenCipher())

        legacy.forEach { (key, value) ->
            assertEquals(value, store.read(key))
            assertFalse("Legacy plaintext key should be removed: $key", prefs.contains(key))
            val encrypted = prefs.getString("encrypted_secret_v1:$key", null)
            assertNotNull(encrypted)
            assertNotEquals(value, encrypted)
        }

        val restarted = EncryptedSettingsSecretStore(prefs, TestTokenCipher())
        legacy.forEach { (key, value) -> assertEquals(value, restarted.read(key)) }
    }

    @Test
    fun writeAllEncryptsValuesAndEmptyValuesRemoveBothRepresentations() {
        val prefs = FeatureTestPreferences(mapOf("brave_api_key" to "legacy"))
        val store = EncryptedSettingsSecretStore(prefs, TestTokenCipher())
        store.writeAll(mapOf("brave_api_key" to "  fresh-secret  ", "tavily_api_key" to ""))
        assertFalse(prefs.contains("brave_api_key"))
        assertEquals("fresh-secret", store.read("brave_api_key"))
        assertFalse(prefs.contains("tavily_api_key"))
        assertFalse(prefs.contains("encrypted_secret_v1:tavily_api_key"))
    }

    @Test
    fun keystoreFailurePreservesLegacyPlaintextForRetry() {
        val prefs = FeatureTestPreferences(mapOf("brave_api_key" to "recoverable"))
        val broken = object : TokenCipher {
            override fun encrypt(value: String): String = error("Keystore unavailable")
            override fun decrypt(value: String): String = error("Keystore unavailable")
        }
        assertEquals("recoverable", EncryptedSettingsSecretStore(prefs, broken).read("brave_api_key"))
        assertEquals("recoverable", prefs.getString("brave_api_key", null))
        assertFalse(prefs.contains("encrypted_secret_v1:brave_api_key"))
    }

    @Test
    fun corruptedCiphertextIsPreservedAndReportedAsUnavailable() {
        val prefs = FeatureTestPreferences(mapOf("encrypted_secret_v1:brave_api_key" to "corrupt"))
        assertNull(EncryptedSettingsSecretStore(prefs, TestTokenCipher()).read("brave_api_key"))
        assertEquals("corrupt", prefs.getString("encrypted_secret_v1:brave_api_key", null))
    }

    @Test
    fun appSettingsEncryptsAndRestoresApiAndMcpCredentials() {
        val prefs = FeatureTestPreferences()
        val cipher = TestTokenCipher()
        val settings = AppSettings(
            prefs,
            HuggingFaceTokenStore(prefs, cipher),
            EncryptedSettingsSecretStore(prefs, cipher)
        )
        val mcpJson = McpConfigCodec.encode(
            listOf(
                McpEndpointConfig(
                    id = "notes",
                    name = "Notes",
                    url = "https://mcp.example.test",
                    bearerToken = "mcp-secret"
                )
            )
        )
        settings.updateSettings {
            it.copy(
                braveApiKey = "brave-secret",
                tavilyApiKey = "tavily-secret",
                localApiBearerToken = "local-secret",
                mcpEndpointsJson = mcpJson
            )
        }

        for ((key, secret) in listOf(
            "brave_api_key" to "brave-secret",
            "tavily_api_key" to "tavily-secret",
            "local_api_bearer_token" to "local-secret"
        )) {
            assertFalse(prefs.contains(key))
            assertNotNull(prefs.getString("encrypted_secret_v1:$key", null))
            assertFalse(prefs.all.values.any { it == secret })
        }
        assertFalse(prefs.contains("mcp_endpoints_json"))
        assertNotNull(prefs.getString("encrypted_secret_v1:mcp_endpoints_json", null))
        assertFalse(prefs.all.values.any { it.toString().contains("mcp-secret") })

        val restored = AppSettings(
            prefs,
            HuggingFaceTokenStore(prefs, TestTokenCipher()),
            EncryptedSettingsSecretStore(prefs, TestTokenCipher())
        ).settings.value
        assertEquals("brave-secret", restored.braveApiKey)
        assertEquals("tavily-secret", restored.tavilyApiKey)
        assertEquals("local-secret", restored.localApiBearerToken)
        assertEquals("mcp-secret", McpConfigCodec.decode(restored.mcpEndpointsJson).single().bearerToken)
    }
}
