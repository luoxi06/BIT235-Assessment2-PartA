/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : AdminServiceImplTest.java
 * Purpose      : Unit tests for the authentication rules. They prove the service accepts the
 *                correct credentials and rejects every other combination.
 */
package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.repository.AdminRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests {@link AdminServiceImpl} without starting a web server.
 *
 * <p>The repository is replaced by a small hand-written in-memory fake, which shows why the
 * service depends on the {@link AdminRepository} interface: production code uses the Spring bean,
 * the test uses whatever object it likes.</p>
 */
class AdminServiceImplTest {

    /** The service under test. */
    private AdminServiceImpl adminService;

    /**
     * Builds a fresh service with a fake repository before every test, so tests cannot affect
     * each other.
     */
    @BeforeEach
    void setUp() {
        // A tiny fake repository holding exactly one account.
        Map<String, Admin> fakeTable = new HashMap<>();
        fakeTable.put("huangchenhang", new Admin("huangchenhang", "123", "Huang Chenhang"));

        // Anonymous class (lambda-like implementation) of the repository interface.
        AdminRepository fakeRepository = username -> Optional.ofNullable(fakeTable.get(username));

        adminService = new AdminServiceImpl(fakeRepository);
    }

    /** The required happy path: the hard-coded name plus "123" must be accepted. */
    @Test
    @DisplayName("Correct username and password return the matching administrator")
    void correctCredentialsAreAccepted() throws InvalidCredentialsException {
        // Act: attempt the login that the assessment says must succeed.
        Admin admin = adminService.authenticate("huangchenhang", "123");

        // Assert: the same account is returned, with its friendly name available for the view.
        assertEquals("huangchenhang", admin.getUsername());
        assertEquals("Huang Chenhang", admin.getDisplayName());
    }

    /** Upper case letters in the username must be accepted because the brief says lower case. */
    @Test
    @DisplayName("Username is compared case-insensitively")
    void usernameIsCaseInsensitive() throws InvalidCredentialsException {
        Admin admin = adminService.authenticate("HuangChenHang", "123");

        assertEquals("huangchenhang", admin.getUsername());
    }

    /** Surrounding spaces are a common typing mistake and must be trimmed away. */
    @Test
    @DisplayName("Surrounding spaces in the username are ignored")
    void usernameIsTrimmed() throws InvalidCredentialsException {
        Admin admin = adminService.authenticate("  huangchenhang  ", "123");

        assertEquals("huangchenhang", admin.getUsername());
    }

    /** A wrong password must fail and must not reveal whether the username existed. */
    @Test
    @DisplayName("Wrong password is rejected")
    void wrongPasswordIsRejected() {
        InvalidCredentialsException exception =
                assertThrows(InvalidCredentialsException.class,
                        () -> adminService.authenticate("huangchenhang", "wrong-password"));

        assertTrue(exception.getMessage().contains("Invalid username or password"));
    }

    /** An unknown username must produce the very same message as a wrong password. */
    @Test
    @DisplayName("Unknown username is rejected with the same message")
    void unknownUsernameIsRejected() {
        InvalidCredentialsException exception =
                assertThrows(InvalidCredentialsException.class,
                        () -> adminService.authenticate("someone-else", "123"));

        assertTrue(exception.getMessage().contains("Invalid username or password"));
    }

    /** Empty input is a validation failure, not an authentication failure. */
    @Test
    @DisplayName("Blank fields are rejected by the validation step")
    void blankFieldsAreRejected() {
        InvalidCredentialsException exception =
                assertThrows(InvalidCredentialsException.class,
                        () -> adminService.authenticate("   ", ""));

        assertTrue(exception.getMessage().contains("Please enter both"));
    }

    /** Null input from a hand-made request must not cause a NullPointerException. */
    @Test
    @DisplayName("Null input is handled gracefully")
    void nullInputIsHandled() {
        assertThrows(InvalidCredentialsException.class, () -> adminService.authenticate(null, null));
    }
}
