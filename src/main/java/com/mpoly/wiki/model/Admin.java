/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : Admin.java
 * Purpose      : Model class that represents a Wiki administrator account (the "M" in MVC).
 */
package com.mpoly.wiki.model;

import java.util.Objects;

/**
 * A single Wiki administrator account.
 *
 * <p>This is a plain Java object (a "model" / entity class). It only holds data and the smallest
 * amount of behaviour needed to protect that data, which keeps the responsibilities of the
 * application separated: the <em>repository</em> decides where accounts come from, the
 * <em>service</em> decides whether a login attempt succeeds, and this class simply represents what
 * an account is.</p>
 *
 * <p>The fields are {@code final} because an account object is built once and never changes, which
 * makes the object immutable and therefore safe to share between requests.</p>
 */
public class Admin {

    /** The login name the administrator types into the Username field (always lower case). */
    private final String username;

    /** The login password the administrator types into the Password field. */
    private final String password;

    /** A friendly name shown on the welcome page after a successful login. */
    private final String displayName;

    /**
     * Creates an administrator account.
     *
     * @param username    the unique login name, for example {@code "huangchenhang"}
     * @param password    the matching password, for example {@code "123"}
     * @param displayName the name used in the welcome message, for example {@code "Huang Chenhang"}
     */
    public Admin(String username, String password, String displayName) {
        // "this.username" is the field; "username" alone is the constructor parameter.
        this.username = username;
        this.password = password;
        this.displayName = displayName;
    }

    /** @return the login name of this administrator. */
    public String getUsername() {
        return username;
    }

    /** @return the password of this administrator. */
    public String getPassword() {
        return password;
    }

    /** @return the friendly name used by the welcome page. */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Checks whether a supplied password matches this account's password.
     *
     * <p>The comparison lives inside the model so that no other class needs to read the password
     * out of the object just to compare it. This is a small example of encapsulation, one of the
     * four object-oriented principles covered in BIT235.</p>
     *
     * @param candidate the password typed by the user (may be {@code null})
     * @return {@code true} when both passwords are equal, otherwise {@code false}
     */
    public boolean passwordMatches(String candidate) {
        // Objects.equals() also handles a null candidate without throwing a NullPointerException.
        return Objects.equals(password, candidate);
    }

    /**
     * Two administrators are the same when they share the same login name.
     *
     * @param other the object to compare with
     * @return {@code true} if {@code other} is an {@code Admin} with an equal username
     */
    @Override
    public boolean equals(Object other) {
        // Step 1: the same reference is always equal to itself.
        if (this == other) {
            return true;
        }
        // Step 2: a different type (or null) can never be equal to an Admin.
        if (!(other instanceof Admin admin)) {
            return false;
        }
        // Step 3: compare the identity field only. The password is deliberately not included.
        return Objects.equals(username, admin.username);
    }

    /**
     * Keeps {@code equals} and {@code hashCode} consistent by deriving the hash from the same field.
     *
     * @return a hash code based on the login name
     */
    @Override
    public int hashCode() {
        return Objects.hash(username);
    }

    /**
     * Text representation used only for debugging and logging; the password is never printed.
     *
     * @return a description of the account without the password
     */
    @Override
    public String toString() {
        return "Admin{username='" + username + "', displayName='" + displayName + "'}";
    }
}
