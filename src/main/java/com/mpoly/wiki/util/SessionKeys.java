/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : SessionKeys.java
 * Purpose      : Central place for the names of values stored in the HTTP session, so a typo in
 *                one controller cannot silently break the login state used by another controller.
 */
package com.mpoly.wiki.util;

/**
 * Constants for the attributes this application keeps in the {@code HttpSession}.
 *
 * <p>Using a constant instead of the raw text {@code "admin"} in several classes is a small but
 * real improvement: the compiler catches a misspelled constant, and changing the name later means
 * editing exactly one line.</p>
 */
public final class SessionKeys {

    /**
     * Session attribute that holds the logged-in {@code Admin}. When it is present the user is
     * considered authenticated; when it is missing the user is treated as a guest.
     */
    public static final String LOGGED_IN_ADMIN = "loggedInAdmin";

    /**
     * Private constructor: a class that only holds constants should never be instantiated.
     */
    private SessionKeys() {
        // Nothing to initialise - this class is a namespace, not an object.
    }
}
