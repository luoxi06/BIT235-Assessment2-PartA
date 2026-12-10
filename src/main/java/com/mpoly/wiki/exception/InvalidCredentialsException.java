/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : InvalidCredentialsException.java
 * Purpose      : Checked exception raised when a login attempt cannot be accepted.
 */
package com.mpoly.wiki.exception;

/**
 * Signals that a login attempt failed.
 *
 * <p>This is a <em>checked</em> exception (it extends {@link Exception}, not
 * {@link RuntimeException}), so Java forces the service implementation to throw it deliberately
 * and the controller to catch it. That makes the failure path visible in the code, which is
 * exactly what we want for an authentication flow.</p>
 *
 * <p>The message is safe to show to the end user: it never reveals whether the username or the
 * password was the part that was wrong.</p>
 */
public class InvalidCredentialsException extends Exception {

    /**
     * Creates the exception with a message that may be displayed on the login screen.
     *
     * @param message human-readable explanation, for example "Invalid username or password."
     */
    public InvalidCredentialsException(String message) {
        // Pass the message to the superclass so getMessage() returns it.
        super(message);
    }
}
