// Name: Huang Chenhang
// Student ID: s1580550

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
