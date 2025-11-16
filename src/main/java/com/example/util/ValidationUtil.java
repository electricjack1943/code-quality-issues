package com.example.util;

/**
 * Validation utility with code smells
 */
public class ValidationUtil {
    
    /**
     * Poor email validation - doesn't catch all cases
     */
    public static boolean isValidEmail(String email) {
        // Very basic validation - missing many edge cases
        return email != null && email.contains("@") && email.contains(".");
    }
    
    /**
     * Duplicate code - same logic as in UserService
     */
    public static boolean isEligible(String name, String email, int age) {
        if (name != null && !name.isEmpty()) {
            if (email != null && email.contains("@")) {
                if (age >= 18 && age <= 100) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Method with high cyclomatic complexity
     */
    public static String validateInput(String input, String type, boolean required,
                                      int minLength, int maxLength, String pattern) {
        String error = "";
        
        if (input == null || input.isEmpty()) {
            if (required) {
                error = "Field is required";
            } else {
                error = "";
            }
        } else {
            if (type != null) {
                if (type.equals("email")) {
                    if (!input.contains("@")) {
                        error = "Invalid email format";
                    } else if (!input.contains(".")) {
                        error = "Invalid email format";
                    } else {
                        if (input.length() < minLength) {
                            error = "Email too short";
                        } else if (input.length() > maxLength) {
                            error = "Email too long";
                        } else {
                            error = "";
                        }
                    }
                } else if (type.equals("phone")) {
                    if (input.length() < 10) {
                        error = "Phone number too short";
                    } else if (input.length() > 15) {
                        error = "Phone number too long";
                    } else {
                        if (pattern != null) {
                            if (!input.matches(pattern)) {
                                error = "Phone number format invalid";
                            } else {
                                error = "";
                            }
                        } else {
                            error = "";
                        }
                    }
                } else if (type.equals("password")) {
                    if (input.length() < minLength) {
                        error = "Password too short";
                    } else if (input.length() > maxLength) {
                        error = "Password too long";
                    } else {
                        if (pattern != null) {
                            if (!input.matches(pattern)) {
                                error = "Password doesn't meet requirements";
                            } else {
                                error = "";
                            }
                        } else {
                            error = "";
                        }
                    }
                } else {
                    if (input.length() < minLength) {
                        error = "Input too short";
                    } else if (input.length() > maxLength) {
                        error = "Input too long";
                    } else {
                        error = "";
                    }
                }
            } else {
                if (input.length() < minLength) {
                    error = "Input too short";
                } else if (input.length() > maxLength) {
                    error = "Input too long";
                } else {
                    error = "";
                }
            }
        }
        
        return error;
    }
}

