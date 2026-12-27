package com.spring26.section2.group13.movieproductionhouse.alif;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordHasherTest {
    @Test
    void hashesWithIndependentSaltsAndVerifiesCorrectPassword() {
        String firstHash = PasswordHasher.hash("demo-password");
        String secondHash = PasswordHasher.hash("demo-password");

        assertNotEquals(firstHash, secondHash);
        assertTrue(PasswordHasher.isHashed(firstHash));
        assertTrue(PasswordHasher.matches("demo-password", firstHash));
        assertFalse(PasswordHasher.matches("wrong-password", firstHash));
    }

    @Test
    void supportsLegacyPlaintextVerificationForLoginMigration() {
        assertTrue(PasswordHasher.matches("legacy-password", "legacy-password"));
        assertFalse(PasswordHasher.matches("wrong-password", "legacy-password"));
        assertFalse(PasswordHasher.matches(null, "legacy-password"));
    }
}
