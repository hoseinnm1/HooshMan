package com.shounak.localmeshai.utils

import android.content.SharedPreferences

/**
 * Encrypts credential-bearing settings with an Android Keystore-backed AES-GCM key.
 *
 * Legacy plaintext values are migrated only after encryption succeeds and the encrypted
 * value is committed. A decryption/key failure returns null and leaves ciphertext untouched.
 */
internal class EncryptedSettingsSecretStore(
    private val prefs: SharedPreferences,
    private val cipher: TokenCipher = KeystoreTokenCipher()
) {
    @Synchronized
    fun read(key: String): String? {
        val encryptedKey = encryptedKey(key)
        if (prefs.contains(encryptedKey)) {
            return runCatching {
                cipher.decrypt(prefs.getString(encryptedKey, "").orEmpty())
            }.getOrNull()
        }

        val legacyValue = prefs.getString(key, "").orEmpty()
        if (legacyValue.isBlank()) return ""
        val encrypted = runCatching { cipher.encrypt(legacyValue) }.getOrNull()
            ?: return legacyValue
        val committed = runCatching {
            prefs.edit()
                .putString(encryptedKey, encrypted)
                .remove(key)
                .commit()
        }.getOrDefault(false)
        return legacyValue.takeIf { committed } ?: legacyValue
    }

    @Synchronized
    fun writeAll(values: Map<String, String>) {
        if (values.isEmpty()) return
        // Encrypt every value before touching preferences so a crypto failure cannot
        // leave a partially migrated set of credentials.
        val encryptedValues = values.mapValues { (_, value) ->
            value.trim().takeIf { it.isNotEmpty() }?.let(cipher::encrypt)
        }
        val editor = prefs.edit()
        encryptedValues.forEach { (key, encrypted) ->
            if (encrypted == null) {
                editor.remove(encryptedKey(key)).remove(key)
            } else {
                editor.putString(encryptedKey(key), encrypted).remove(key)
            }
        }
        check(editor.commit()) { "Could not save encrypted settings secrets" }
    }

    private fun encryptedKey(key: String): String = ENCRYPTED_PREFIX + key

    private companion object {
        const val ENCRYPTED_PREFIX = "encrypted_secret_v1:"
    }
}
