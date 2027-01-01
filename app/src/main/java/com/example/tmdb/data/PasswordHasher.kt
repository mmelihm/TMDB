package com.example.tmdb.data

import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

object PasswordHasher {
    private const val PREFIX = "tmdb-pbkdf2"
    private const val ITERATIONS = 120_000
    private const val KEY_LENGTH_BITS = 256
    private const val SALT_LENGTH_BYTES = 16
    private val secureRandom = SecureRandom()

    fun hash(password: String): String {
        val salt = ByteArray(SALT_LENGTH_BYTES).also(secureRandom::nextBytes)
        val algorithm = preferredAlgorithm()
        val derivedKey = deriveKey(password, salt, ITERATIONS, algorithm)
        return listOf(PREFIX, algorithm, ITERATIONS.toString(), salt.toHex(), derivedKey.toHex())
            .joinToString("$")
    }

    fun verify(password: String, storedPassword: String): Boolean {
        if (!isHashed(storedPassword)) {
            return MessageDigest.isEqual(
                password.toByteArray(StandardCharsets.UTF_8),
                storedPassword.toByteArray(StandardCharsets.UTF_8)
            )
        }

        val parts = storedPassword.split('$')
        if (parts.size != 5 || parts[0] != PREFIX) return false

        val iterations = parts[2].toIntOrNull() ?: return false
        if (iterations !in 10_000..500_000) return false
        val salt = parts[3].fromHex() ?: return false
        val expectedKey = parts[4].fromHex() ?: return false
        if (salt.size != SALT_LENGTH_BYTES || expectedKey.size != KEY_LENGTH_BITS / 8) {
            return false
        }

        if (parts[1] !in setOf("PBKDF2WithHmacSHA256", "PBKDF2WithHmacSHA1")) {
            return false
        }
        val actualKey = try {
            deriveKey(password, salt, iterations, parts[1])
        } catch (_: NoSuchAlgorithmException) {
            return false
        }
        return MessageDigest.isEqual(expectedKey, actualKey)
    }

    fun isHashed(storedPassword: String): Boolean = storedPassword.startsWith("$PREFIX$")

    private fun preferredAlgorithm(): String =
        try {
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
            "PBKDF2WithHmacSHA256"
        } catch (_: NoSuchAlgorithmException) {
            "PBKDF2WithHmacSHA1"
        }

    private fun deriveKey(
        password: String,
        salt: ByteArray,
        iterations: Int,
        algorithm: String
    ): ByteArray {
        val keySpec = PBEKeySpec(password.toCharArray(), salt, iterations, KEY_LENGTH_BITS)
        return try {
            SecretKeyFactory.getInstance(algorithm).generateSecret(keySpec).encoded
        } finally {
            keySpec.clearPassword()
        }
    }

    private fun ByteArray.toHex(): String {
        val hexDigits = "0123456789abcdef"
        return buildString(size * 2) {
            for (byte in this@toHex) {
                val value = byte.toInt() and 0xff
                append(hexDigits[value ushr 4])
                append(hexDigits[value and 0x0f])
            }
        }
    }

    private fun String.fromHex(): ByteArray? {
        if (length % 2 != 0) return null
        val result = ByteArray(length / 2)
        for (index in result.indices) {
            val high = this[index * 2].digitToIntOrNull(16) ?: return null
            val low = this[index * 2 + 1].digitToIntOrNull(16) ?: return null
            result[index] = ((high shl 4) or low).toByte()
        }
        return result
    }
}
