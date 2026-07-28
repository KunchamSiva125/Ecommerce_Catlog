package com.ecommerce.dao;

import com.ecommerce.model.User;

/**
 * Interface for User Data Access Object.
 */
public interface UserDAO {
    void addUser(User user);
    User getUserByUsername(String username);
}
