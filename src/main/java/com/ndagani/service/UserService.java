package com.ndagani.service;
import com.ndagani.dao.UserDAO;

import com.ndagani.model.User;
import java.util.List;

public class UserService {
   private final UserDAO userDAO = new UserDAO();

   public List<User> getAllUsers() {
    return userDAO.getAllUsers();
}
public User getUserById(int userId) {
    return userDAO.getUserById(userId);
}

public User getUserByUsername(String username) {
    return userDAO.getUserByUsername(username);
}

public void addUser(User user) {

    if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
        throw new IllegalArgumentException("Username is required.");
    }

  if (user.getRole() == null ||
    (!user.getRole().equals("ADMIN") &&
     !user.getRole().equals("SUPERVISOR") &&
     !user.getRole().equals("CASHIER"))) {

    throw new IllegalArgumentException("Invalid user role.");
}
    if (userDAO.getUserByUsername(user.getUsername()) != null) {
        throw new IllegalArgumentException("Username already exists.");
    }

    userDAO.addUser(user);
}


public void updateUserRole(int userId, String role) {

    if (userId <= 0) {
        throw new IllegalArgumentException("Invalid user ID.");
    }

    if (role == null ||
        (!role.equals("ADMIN") &&
         !role.equals("SUPERVISOR") &&
         !role.equals("CASHIER"))) {

        throw new IllegalArgumentException("Invalid user role.");
    }

    userDAO.updateUserRole(userId, role);
}
public void deleteUser(int userId) {

    if (userId <= 0) {
        throw new IllegalArgumentException("Invalid user ID.");
    }

    userDAO.deleteUser(userId);
}
}
