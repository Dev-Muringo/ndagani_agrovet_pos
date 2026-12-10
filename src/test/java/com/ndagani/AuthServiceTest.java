package com.ndagani;

import com.ndagani.model.User;
import com.ndagani.service.AuthService;

public class AuthServiceTest {

    public static void main(String[] args) {

        AuthService authService = new AuthService();

        try {
            User user = authService.authenticate("Nicole", "Admin23");

            System.out.println("Login successful!");
            System.out.println("Username: " + user.getUsername());
            System.out.println("Role: " + user.getRole());

        } catch (IllegalArgumentException e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }
}

//mvn test-compile exec:java '-Dexec.mainClass=com.ndagani.AuthServiceTest' '-Dexec.classpathScope=test'

