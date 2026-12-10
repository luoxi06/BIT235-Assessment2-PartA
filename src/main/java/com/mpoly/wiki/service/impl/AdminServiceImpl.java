/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : AdminServiceImpl.java
 * Purpose      : Service implementation - contains the authentication and validation logic.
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
 * Default implementation of {@link AdminService}.
 *
 * <p>This class holds the two rules that make up "logging in":</p>
 * <ol>
 *     <li><strong>Validation</strong> - both fields must contain something (checked here, in the
 *         service, so a second controller could not skip the check).</li>
 *     <li><strong>Authentication</strong> - the username must exist and the password must match.</li>
 * </ol>
 *
 * <p>Dependencies are injected through the constructor rather than created with {@code new}. That
 * keeps the class testable: a unit test can pass in a simple fake repository.</p>
 */
@Service
public class AdminServiceImpl implements AdminService {

    /** Logger used to record failed attempts. Logging is our easiest audit trail in Part A. */
    private static final Logger LOGGER = LoggerFactory.getLogger(AdminServiceImpl.class);

    /**
     * One generic message for every credential failure. Using a single message means an attacker
     * cannot tell a valid username from an invalid one.
     */
    private static final String GENERIC_FAILURE_MESSAGE = "Invalid username or password. Please try again.";

    /** Message shown when one or both fields were submitted empty. */
    private static final String EMPTY_FIELD_MESSAGE = "Please enter both a username and a password.";

    /** The data-access object this service delegates storage questions to. */
    private final AdminRepository adminRepository;

    /**
     * Constructor injection: Spring supplies the repository bean when it creates this service.
     *
     * @param adminRepository the repository used to look administrator accounts up
     */
    public AdminServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    /**
     * {@inheritDoc}
     *
     * <p>The method works in four small steps: validate, normalise, look up, compare.</p>
     */
    @Override
    public Admin authenticate(String username, String password) throws InvalidCredentialsException {

        // ---- Step 1: validation -----------------------------------------------------------
        // trim() removes leading/trailing spaces so " huangchenhang " is treated like "huangchenhang".
        String normalisedUsername = (username == null) ? "" : username.trim();
        // A password is taken exactly as typed (spaces inside a password are meaningful), but we
        // still reject a value that is empty or whitespace only.
        String suppliedPassword = (password == null) ? "" : password;

        if (normalisedUsername.isEmpty() || suppliedPassword.isEmpty()) {
            // Reject empty submissions before touching the repository.
            throw new InvalidCredentialsException(EMPTY_FIELD_MESSAGE);
        }

        // ---- Step 2: normalisation --------------------------------------------------------
        // The assessment specifies the acceptable username is the first name in LOWER CASE, so the
        // input is converted to lower case to make the login forgiving about capital letters.
        String lookupUsername = normalisedUsername.toLowerCase();

        // ---- Step 3: look the account up --------------------------------------------------
        // Optional means "an Admin, or nothing" - no null checks that could be forgotten.
        Optional<Admin> maybeAdmin = adminRepository.findByUsername(lookupUsername);

        // ---- Step 4: verify the password --------------------------------------------------
        if (maybeAdmin.isEmpty() || !maybeAdmin.get().passwordMatches(suppliedPassword)) {
            // Log the attempted username (never the password) so failures can be traced.
            LOGGER.warn("Rejected login attempt for username '{}'", lookupUsername);
            // Throw the generic failure so the UI cannot leak which part was wrong.
            throw new InvalidCredentialsException(GENERIC_FAILURE_MESSAGE);
        }

        // Reaching this line means both the username and the password were correct.
        Admin authenticatedAdmin = maybeAdmin.get();
        LOGGER.info("Administrator '{}' logged in successfully", authenticatedAdmin.getUsername());
        return authenticatedAdmin;
    }
}
