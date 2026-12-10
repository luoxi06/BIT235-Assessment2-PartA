/*
 * BIT235 Object Oriented Programming - Assessment 2, Part A (Wiki Administrator Login)
 * Student Name : Huang Chenhang
 * Student ID   : s1580550
 * File         : AdminRepository.java
 * Purpose      : Repository interface - the ONLY part of the application that knows where
 *                administrator accounts are stored.
 */
package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Admin;

import java.util.Optional;

/**
 * Data-access contract for administrator accounts.
 *
 * <p>The rest of the application depends on this interface rather than on a concrete storage
 * technique. Part A stores the accounts in memory (hard coded, as the assessment requires). For
 * Part B the same interface can be implemented by a JPA/Spring Data repository that talks to the
 * Markdown/database storage, and no controller or service code has to change. This is the
 * "program to an interface" idea and it is the main reason the MVC layers stay loosely coupled.</p>
 */
public interface AdminRepository {

    /**
     * Looks up a single administrator by login name.
     *
     * @param username the login name to search for (already normalised by the service layer)
     * @return an {@link Optional} containing the matching account, or an empty {@code Optional}
     *         when no account has that username. Returning {@code Optional} instead of {@code null}
     *         forces the caller to think about the "not found" case.
     */
    Optional<Admin> findByUsername(String username);
}
