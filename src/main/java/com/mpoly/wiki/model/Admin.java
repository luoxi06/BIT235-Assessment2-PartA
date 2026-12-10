/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Model class for one administrator account. It only holds the username,
 * the password and the name to show after a successful login.
 */
package com.mpoly.wiki.model;

import java.util.Objects;

/**
 * One wiki administrator account.
 */
public class Admin {

    // Login name typed in the Username box. Always stored in lower case.
    private final String username;

    // Password typed in the Password box.
    private final String password;

    // Friendly name used by the welcome page.
    private final String displayName;

    /**
     * Creates an account.
     *
     * @param username    login name, for example "huangchenhang"
     * @param password    matching password, for example "123"
     * @param displayName name shown on the welcome page
     */
    public Admin(String username, String password, String displayName) {
        // "this.x" is the field, "x" is the parameter passed in.
        this.username = username;
        this.password = password;
        this.displayName = displayName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Compares the typed password with the stored one.
     *
     * @param typed the password the user submitted
     * @return true when both are the same
     */
    public boolean passwordMatches(String typed) {
        // Objects.equals also copes with a null argument instead of throwing.
        return Objects.equals(password, typed);
    }
}
