package com.ecommerce.service;

import com.ecommerce.dao.UserDAO;
import com.ecommerce.dao.UserDAOImpl;
import com.ecommerce.model.User;

/**
 * Service class handling business logic for users.
 */
public class UserService {

    private final UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAOImpl();
    }

    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    /**
     * Authenticates a user by username and password.
     * @return User object if credentials match, null otherwise.
     */
    public User authenticate(String username, String password) {
        if (username == null || password == null || username.trim().isEmpty()) {
            return null;
        }

        User user = userDAO.getUserByUsername(username);
        if (user != null) {
            // Note: In a real-world scenario, you would hash the incoming password 
            // and compare it with the stored hash instead of plain-text comparison.
            if (user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Registers a new user.
     * @throws Exception if username already exists or validation fails.
     */
    public void registerUser(String name, String email, String username, String password, String role) throws Exception {
        if (username == null || username.trim().isEmpty()) {
            throw new Exception("Username cannot be empty.");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new Exception("Password cannot be empty.");
        }

        User existingUser = userDAO.getUserByUsername(username);
        if (existingUser != null) {
            throw new Exception("Username already exists. Please choose another.");
        }

        User newUser = new User(0, name, email, username, password, role != null ? role : "USER");
        userDAO.addUser(newUser);
    }
}
