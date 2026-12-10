// Name: Huang Chenhang
// Student ID: s1580550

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
