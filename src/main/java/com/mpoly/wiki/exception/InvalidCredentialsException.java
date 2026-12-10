/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Thrown when a login attempt cannot be accepted. The message it carries is
 * shown to the user, so it must not say whether the username or the password
 * was the wrong part.
 */
package com.mpoly.wiki.exception;

/**
 * Login failed: either a field was empty or the credentials were wrong.
 */
public class InvalidCredentialsException extends Exception {

    public InvalidCredentialsException(String message) {
        // Pass the message up to Exception so getMessage() returns it.
        super(message);
    }
}
