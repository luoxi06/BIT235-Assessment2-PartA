// Name: Huang Chenhang
// Student ID: s1580550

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
