/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Unit tests for the login rules. The repository is replaced with a small fake,
 * which works because the service only depends on the AdminRepository interface.
 */
package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.repository.AdminRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for {@link AdminServiceImpl}.
 */
class AdminServiceImplTest {

    private AdminServiceImpl adminService;

    @BeforeEach
    void setUp() {
        // Fake repository with one account, so no Spring and no database needed.
        Map<String, Admin> table = new HashMap<>();
        table.put("huangchenhang", new Admin("huangchenhang", "123", "Huang Chenhang"));

        AdminRepository fakeRepository = username -> Optional.ofNullable(table.get(username));

        adminService = new AdminServiceImpl(fakeRepository);
    }

    @Test
    void correctCredentialsAreAccepted() throws InvalidCredentialsException {
        // The pair from the brief has to be accepted.
        Admin admin = adminService.authenticate("huangchenhang", "123");

        assertEquals("huangchenhang", admin.getUsername());
        assertEquals("Huang Chenhang", admin.getDisplayName());
    }

    @Test
    void usernameIsCaseInsensitive() throws InvalidCredentialsException {
        // Capital letters in the username should not matter.
        Admin admin = adminService.authenticate("HuangChenHang", "123");

        assertEquals("huangchenhang", admin.getUsername());
    }

    @Test
    void usernameIsTrimmed() throws InvalidCredentialsException {
        // Spaces around the username are ignored.
        Admin admin = adminService.authenticate("  huangchenhang  ", "123");

        assertEquals("huangchenhang", admin.getUsername());
    }

    @Test
    void wrongPasswordIsRejected() {
        InvalidCredentialsException e = assertThrows(InvalidCredentialsException.class,
                () -> adminService.authenticate("huangchenhang", "wrong-password"));

        assertTrue(e.getMessage().contains("Invalid username or password"));
    }

    @Test
    void unknownUsernameIsRejected() {
        // Same message as a wrong password on purpose.
        InvalidCredentialsException e = assertThrows(InvalidCredentialsException.class,
                () -> adminService.authenticate("someone-else", "123"));

        assertTrue(e.getMessage().contains("Invalid username or password"));
    }

    @Test
    void blankFieldsAreRejected() {
        // Empty input fails the validation step, not the comparison step.
        InvalidCredentialsException e = assertThrows(InvalidCredentialsException.class,
                () -> adminService.authenticate("   ", ""));

        assertTrue(e.getMessage().contains("Please enter both"));
    }

    @Test
    void nullInputIsHandled() {
        // A null from a hand-made request must not cause a NullPointerException.
        assertThrows(InvalidCredentialsException.class, () -> adminService.authenticate(null, null));
    }
}
