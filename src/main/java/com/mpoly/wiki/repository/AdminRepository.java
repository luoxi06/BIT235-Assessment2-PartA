/*
 * Huang Chenhang - s1580550
 * BIT235 Assessment 2, Part A
 *
 * Repository interface. Only this layer knows where admin accounts are kept,
 * so the service can ask for an account without caring about the storage.
 */
package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Admin;

import java.util.Optional;

/**
 * Data access for administrator accounts.
 */
public interface AdminRepository {

    /**
     * Looks up one account by login name.
     *
     * @param username the lower case login name to look for
     * @return the account, or an empty Optional when there is no such username
     */
    Optional<Admin> findByUsername(String username);
}
