/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * In-memory version of AdminRepository. Part A does not use a database, so the
 * one acceptable account is hard coded here and kept in a HashMap.
 */
package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Admin;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Keeps the admin account in memory instead of in a database.
 */
@Repository
public class InMemoryAdminRepository implements AdminRepository {

    // The only login name that is accepted: my first name in lower case.
    public static final String ACCEPTABLE_USERNAME = "huangchenhang";

    // The only password that is accepted.
    public static final String ACCEPTABLE_PASSWORD = "123";

    // Name printed on the welcome page after a successful login.
    private static final String DISPLAY_NAME = "Huang Chenhang";

    // Keyed by username, so finding an account is one map lookup.
    private final Map<String, Admin> adminsByUsername = new HashMap<>();

    // Spring calls this once at start-up. Putting the account in the map here
    // means it only has to be created in one place.
    public InMemoryAdminRepository() {
        Admin admin = new Admin(ACCEPTABLE_USERNAME, ACCEPTABLE_PASSWORD, DISPLAY_NAME);
        adminsByUsername.put(admin.getUsername(), admin);
    }

    @Override
    public Optional<Admin> findByUsername(String username) {
        // A null name cannot match anything, so return straight away.
        if (username == null) {
            return Optional.empty();
        }
        // Map.get returns null for a missing key; wrap it so the caller has to check.
        return Optional.ofNullable(adminsByUsername.get(username));
    }
}
