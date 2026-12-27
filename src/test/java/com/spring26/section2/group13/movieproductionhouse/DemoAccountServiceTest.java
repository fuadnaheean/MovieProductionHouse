package com.spring26.section2.group13.movieproductionhouse;

import org.junit.jupiter.api.Test;

import java.net.URL;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

class DemoAccountServiceTest {
    @Test
    void providesEightDistinctAccountsWithEightFeaturesPerRole() {
        assertEquals(8, DemoAccountService.getAccounts().size());
        assertEquals(8, new HashSet<>(DemoAccountService.getRoles()).size());

        for (String role : DemoAccountService.getRoles()) {
            assertEquals(8, RoleDashboardController.getFeatureNames(role).size(), role);
            assertEquals(8, RoleDashboardController.getFeatureResources(role).size(), role);
            for (String resource : RoleDashboardController.getFeatureResources(role)) {
                URL screen = RoleDashboardController.class.getResource(resource);
                assertNotNull(screen, role + " screen " + resource);
            }
        }
    }

    @Test
    void authenticatesEmailsWithoutCaseSensitivityAndRejectsWrongPasswords() {
        var account = DemoAccountService.authenticate(" ACTOR@MOVIEHOUSE.TEST ", "Actor123!");

        assertTrue(account.isPresent());
        assertEquals("Actor", account.get().role());
        for (var demoAccount : DemoAccountService.getAccounts()) {
            assertEquals(demoAccount,
                    DemoAccountService.authenticate(demoAccount.email(), demoAccount.password()).orElseThrow());
        }
        assertTrue(DemoAccountService.authenticate("actor@moviehouse.test", "wrong").isEmpty());
        assertTrue(DemoAccountService.authenticate(null, "Actor123!").isEmpty());
    }
}
