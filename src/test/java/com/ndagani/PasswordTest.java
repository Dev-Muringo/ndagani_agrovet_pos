package com.ndagani;

import com.ndagani.utils.PasswordUtil;

public class PasswordTest {

    public static void main(String[] args) {

        String password = "Mary@123";

        String hashedPassword = PasswordUtil.hashPassword(password);

        System.out.println("Generated hash: " + hashedPassword);

        boolean correctPassword =
                PasswordUtil.verifyPassword("Mary@123", hashedPassword);

        boolean wrongPassword =
                PasswordUtil.verifyPassword("Wrong123", hashedPassword);

        System.out.println("Correct password: " + correctPassword);
        System.out.println("Wrong password: " + wrongPassword);
    }
}