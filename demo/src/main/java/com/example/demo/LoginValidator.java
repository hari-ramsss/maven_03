package com.example.demo;

public class LoginValidator {

    /**
     * Validates username
     * Requirements: 3-20 characters, alphanumeric and underscore only
     */
    public static boolean isValidUsername(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        if (username.length() < 3 || username.length() > 20) {
            return false;
        }
        return username.matches("^[a-zA-Z0-9_]+$");
    }

    /**
     * Validates password
     * Requirements: minimum 6 characters
     */
    public static boolean isValidPassword(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        return password.length() >= 6;
    }

    /**
     * Validates complete login (username and password)
     */
    public static boolean isValidLogin(String username, String password) {
        return isValidUsername(username) && isValidPassword(password);
    }
}
