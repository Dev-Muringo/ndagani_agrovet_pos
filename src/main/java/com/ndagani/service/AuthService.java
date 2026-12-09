package com.ndagani.service;

import com.ndagani.dao.UserDAO;
import com.ndagani.model.User;
import com.ndagani.utils.PasswordUtil;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    public User authenticate(String username, String password) {

        if (username == null || username.isBlank() ||
            password == null || password.isBlank()) {

            throw new IllegalArgumentException(
                "Username and password are required."
            );
        }

        User user = userDAO.getUserByUsername(username);

        if (user == null ||
            !PasswordUtil.verifyPassword(
                password, user.getPasswordHash())) {

            throw new IllegalArgumentException(
                "Invalid username or password."
            );
        }

        return user;
    }
}