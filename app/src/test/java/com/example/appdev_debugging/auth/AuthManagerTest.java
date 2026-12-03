package com.example.appdev_debugging.auth;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.appdev_debugging.data.InMemoryUserRepository;
import com.example.appdev_debugging.data.model.User;

import org.junit.Test;

public class AuthManagerTest {

    @Test
    public void mixedCaseEmailIsNormalizedForStorageLoginAndDuplicateChecks() {
        AuthManager authManager = new AuthManager(new InMemoryUserRepository());

        AuthResult registration = authManager.register(
                "Juan Dela Cruz",
                "Juan.DelaCruz@Mail.com",
                "Abcd1234",
                "Abcd1234");

        assertTrue(registration.isSuccess());

        User storedUser = authManager.getUser("JUAN.DELACRUZ@MAIL.COM");
        assertEquals("juan.delacruz@mail.com", storedUser.getEmail());

        assertTrue(authManager.login("Juan.DelaCruz@Mail.com", "Abcd1234").isSuccess());
        assertTrue(authManager.login("juan.delacruz@mail.com", "Abcd1234").isSuccess());

        AuthResult duplicateRegistration = authManager.register(
                "Juan Dela Cruz",
                "juan.delacruz@mail.com",
                "Abcd1234",
                "Abcd1234");

        assertFalse(duplicateRegistration.isSuccess());
        assertEquals(AuthResult.Field.EMAIL, duplicateRegistration.getField());
    }
}
