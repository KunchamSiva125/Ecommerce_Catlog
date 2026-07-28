package com.ecommerce.controller;

import com.ecommerce.service.UserService;

/**
 * Controller class to manage interactions between UI and User Service.
 */
public class UserController {

    private final UserService userService;

    public UserController() {
        this.userService = new UserService();
    }

    public com.ecommerce.model.User login(String username, String password) {
        return userService.authenticate(username, password);
    }

    public void register(String name, String email, String username, String password, String role) throws Exception {
        userService.registerUser(name, email, username, password, role);
    }
}
