/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Names of the values kept in the HTTP session. Using constants instead of the
 * plain strings means a typo becomes a compile error instead of a silent bug.
 */
package com.mpoly.wiki.util;

/**
 * Session attribute names used by the login flow.
 */
public final class SessionKeys {

    // Set after a successful login; the welcome page checks it to know whether
    // the visitor is signed in.
    public static final String LOGGED_IN_ADMIN = "loggedInAdmin";

    // Nothing to create: this class only holds constants.
    private SessionKeys() {
    }
}
