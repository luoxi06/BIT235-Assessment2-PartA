/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : InMemoryAdminRepository.java
 * Purpose      : Concrete implementation of AdminRepository that keeps the hard-coded
 *                administrator account in a Java collection instead of a database.
 */
package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Admin;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Repository that stores the administrator account in memory.
 *
 * <p>Assessment Part A explicitly states that authentication must <strong>not</strong> involve a
 * database, so exactly one acceptable account is hard coded here: the username is the student's
 * first name in lower case and the password is {@code "123"}, as required by the brief.</p>
 *
 * <p>{@code @Repository} marks this class as a Spring-managed bean. Its extra benefit over
 * {@code @Component} is that Spring also translates low-level persistence exceptions here (not
 * needed in Part A, but useful later).</p>
 */
@Repository
public class InMemoryAdminRepository implements AdminRepository {

    // ---------------------------------------------------------------------------------------
    // Hard-coded credentials required by the assessment brief:
    //   "Your first name in lower case"  +  password "123"
    // Student: Huang Chenhang  ->  username "huangchenhang", password "123"
    // ---------------------------------------------------------------------------------------

    /** The single acceptable login name (first name in lower case, no spaces). */
    public static final String ACCEPTABLE_USERNAME = "huangchenhang";

    /** The single acceptable password. */
    public static final String ACCEPTABLE_PASSWORD = "123";

    /** The friendly name displayed in the welcome message after a successful login. */
    private static final String DISPLAY_NAME = "Huang Chenhang";

    /**
     * In-memory "table" of administrators, keyed by username so that a lookup is O(1).
     * A HashMap is the simplest collection that behaves like a primary-key index.
     */
    private final Map<String, Admin> adminsByUsername = new HashMap<>();

    /**
     * Builds the repository and seeds it with the one acceptable account.
     *
     * <p>Spring calls this constructor once, when the application starts. Seeding in the
     * constructor means the map is fully built and never changes afterwards, so the repository is
     * safe to use from many web requests at the same time.</p>
     */
    public InMemoryAdminRepository() {
        // Create the single administrator account from the hard-coded constants above.
        Admin seededAdmin = new Admin(ACCEPTABLE_USERNAME, ACCEPTABLE_PASSWORD, DISPLAY_NAME);
        // Store it in the map, using its username as the lookup key.
        adminsByUsername.put(seededAdmin.getUsername(), seededAdmin);
    }

    /**
     * {@inheritDoc}
     *
     * <p>{@code Map.get} returns {@code null} when the key is missing; {@code Optional.ofNullable}
     * converts that result into the empty {@code Optional} the interface promises.</p>
     */
    @Override
    public Optional<Admin> findByUsername(String username) {
        // Guard clause: a null username can never match an account, so answer immediately.
        if (username == null) {
            return Optional.empty();
        }
        // Look the account up in the map and wrap the result so the caller must handle "missing".
        return Optional.ofNullable(adminsByUsername.get(username));
    }
}
