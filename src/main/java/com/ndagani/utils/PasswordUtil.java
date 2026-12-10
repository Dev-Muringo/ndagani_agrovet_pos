package com.ndagani.utils;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordUtil {

    public static String hashPassword(String password) {

        return BCrypt.withDefaults()
                .hashToString(12, password.toCharArray());
    }
    public static boolean verifyPassword(String password, String passwordHash) {

    return BCrypt.verifyer()
            .verify(password.toCharArray(), passwordHash)
            .verified;
}


}