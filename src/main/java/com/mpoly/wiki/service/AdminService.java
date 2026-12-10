/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : AdminService.java
 * Purpose      : Service interface - declares the business operation "authenticate an admin".
 */
package com.mpoly.wiki.service;

import com.mpoly.wiki.exception.InvalidCredentialsException;
import com.mpoly.wiki.model.Admin;

/**
 * Business-logic contract for administrator authentication.
 *
 * <p>Controllers must never talk to a repository directly, because then the login rules would be
 * duplicated inside the web layer and could not be reused or unit tested on their own. The
 * controller asks this service "are these credentials acceptable?", and only this service decides
 * how that question is answered.</p>
 */
public interface AdminService {

    /**
     * Attempts to authenticate a Wiki administrator.
     *
     * <p>The implementation is responsible for trimming and validating the raw input as well as
     * comparing the credentials, so callers receive either a real {@link Admin} or a clear reason
     * why the attempt failed.</p>
     *
     * @param username the raw username typed into the form (may be {@code null} or blank)
     * @param password the raw password typed into the form (may be {@code null} or blank)
     * @return the authenticated administrator, never {@code null}
     * @throws InvalidCredentialsException when a field is blank, the username is unknown or the
     *                                     password is wrong
     */
    Admin authenticate(String username, String password) throws InvalidCredentialsException;
}
