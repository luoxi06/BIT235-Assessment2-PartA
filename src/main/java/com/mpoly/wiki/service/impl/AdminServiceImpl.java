/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * The login rules: both boxes have to be filled in, the username has to exist
 * and the password has to match. Kept in the service layer so the controller
 * only deals with HTTP.
 */
package com.mpoly.wiki.service.impl;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.model.Admin;
import com.mpoly.wiki.repository.AdminRepository;
import com.mpoly.wiki.service.AdminService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Default implementation of AdminService.
 */
@Service
public class AdminServiceImpl implements AdminService {

    // Used to record rejected attempts in the console log.
    private static final Logger LOGGER = LoggerFactory.getLogger(AdminServiceImpl.class);

    // Same message for a wrong username and a wrong password, so the page does
    // not tell an attacker which one was right.
    private static final String GENERIC_FAILURE_MESSAGE =
            "Invalid username or password. Please try again.";

    // Shown when one of the boxes was left empty.
    private static final String EMPTY_FIELD_MESSAGE =
            "Please enter both a username and a password.";

    // The repository is passed in by Spring instead of being created here, which
    // makes it easy to swap for a fake in the unit test.
    private final AdminRepository adminRepository;

    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public Admin authenticate(String username, String password) throws InvalidCredentialsException {

        // trim() drops spaces before and after, so " huangchenhang " still works.
        String cleanUsername = (username == null) ? "" : username.trim();

        // The password is used exactly as typed, spaces included.
        String cleanPassword = (password == null) ? "" : password;

        // Validation first: an empty box is not a credential problem.
        if (cleanUsername.isEmpty() || cleanPassword.isEmpty()) {
            throw new InvalidCredentialsException(EMPTY_FIELD_MESSAGE);
        }

        // The brief says the username is the first name in lower case, so make the
        // input lower case before comparing.
        String lookupUsername = cleanUsername.toLowerCase();

        // Optional means "an account or nothing", so there is no null to check.
        Optional<Admin> found = adminRepository.findByUsername(lookupUsername);

        // Reject when the username is unknown or the password does not match.
        if (found.isEmpty() || !found.get().passwordMatches(cleanPassword)) {
            LOGGER.warn("Rejected login attempt for username '{}'", lookupUsername);
            throw new InvalidCredentialsException(GENERIC_FAILURE_MESSAGE);
        }

        // Both parts were correct, so the account can be handed back.
        LOGGER.info("Administrator '{}' logged in", found.get().getUsername());
        return found.get();
    }
}
