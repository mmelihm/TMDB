package com.example.tmdb.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PasswordHasherTest {
    @Test
    fun hashCanBeVerifiedAndUsesDifferentSaltEachTime() {
        val firstHash = PasswordHasher.hash("correct horse battery staple")
        val secondHash = PasswordHasher.hash("correct horse battery staple")

        assertTrue(PasswordHasher.isHashed(firstHash))
        assertTrue(PasswordHasher.verify("correct horse battery staple", firstHash))
        assertFalse(PasswordHasher.verify("incorrect password", firstHash))
        assertFalse(firstHash == secondHash)
    }

    @Test
    fun legacyPlaintextPasswordsCanBeVerifiedForUpgrade() {
        assertTrue(PasswordHasher.verify("legacy-password", "legacy-password"))
        assertFalse(PasswordHasher.verify("wrong-password", "legacy-password"))
    }
}
