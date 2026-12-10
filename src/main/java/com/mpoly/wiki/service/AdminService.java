/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Service interface. The controller asks this layer whether a username and
 * password are acceptable; the controller never checks them itself.
 */
package com.mpoly.wiki.service;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.model.Admin;

/**
 * Authentication rules for the wiki administrator.
 */
public interface AdminService {

    /**
     * Checks a login attempt.
     *
     * @param username what the user typed in the Username box
     * @param password what the user typed in the Password box
     * @return the matched account, never null
     * @throws InvalidCredentialsException when a field is empty, the username is
     *                                     unknown or the password does not match
     */
    Admin authenticate(String username, String password) throws InvalidCredentialsException;
}
