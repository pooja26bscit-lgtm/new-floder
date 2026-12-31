package com.markiva.service;

import com.markiva.model.LearningClass;

import java.util.regex.Pattern;

/**
 * Validates mandatory user login credentials (Name, Email ID, Password, and Learning Class) for Markiva.
 */
public final class AuthService {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    public static final int MIN_PASSWORD_LENGTH = 6;

    private AuthService() {
    }

    public static ValidationResult validateLogin(String name, String email, String password, LearningClass learningClass) {
        if (name == null || name.trim().length() < 2) {
            return ValidationResult.fail("Please enter your full name (at least 2 characters).");
        }
        if (email == null || !EMAIL_PATTERN.matcher(email.trim()).matches()) {
            return ValidationResult.fail("Please enter a valid Email ID (e.g. name@example.com).");
        }
        if (password == null || password.length() < MIN_PASSWORD_LENGTH) {
            return ValidationResult.fail("Password must be at least " + MIN_PASSWORD_LENGTH + " characters.");
        }
        if (learningClass == null) {
            return ValidationResult.fail("Please select the class you are learning in.");
        }
        return ValidationResult.ok();
    }

    public static final class ValidationResult {
        private final boolean valid;
        private final String message;

        private ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }

        public static ValidationResult ok() {
            return new ValidationResult(true, "");
        }

        public static ValidationResult fail(String message) {
            return new ValidationResult(false, message);
        }

        public boolean isValid() {
            return valid;
        }

        public String getMessage() {
            return message;
        }
    }
}
