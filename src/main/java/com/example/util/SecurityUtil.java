package com.example.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
 * Security utility with poor security practices
 */
public class SecurityUtil {
    
    // Weak encryption algorithm - DES is deprecated and insecure
    private static final String ALGORITHM = "DES";
    
    // Hardcoded encryption key - SECURITY ISSUE
    private static final String SECRET_KEY = "12345678"; // DES requires 8 bytes, but this is weak
    
    /**
     * Weak encryption using deprecated DES algorithm
     */
    public static String encrypt(String data, String key) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encrypted = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            // Exception swallowed
            return data;
        }
    }
    
    /**
     * Weak MD5 hashing - should use bcrypt, scrypt, or Argon2
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5"); // MD5 is cryptographically broken
            byte[] hash = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            // Exception swallowed
            return password;
        }
    }
    
    /**
     * Hardcoded admin credentials - CRITICAL SECURITY ISSUE
     */
    public static boolean isAdmin(String username, String password) {
        // Hardcoded credentials - never do this!
        return "admin".equals(username) && "admin123".equals(password);
    }
    
    /**
     * Weak password validation
     */
    public static boolean validatePassword(String password) {
        // Very weak validation - only checks length
        return password != null && password.length() >= 4;
    }
    
    /**
     * Exposes sensitive information in logs
     */
    public static void logSensitiveData(String data) {
        // Logging sensitive data - security issue
        System.out.println("Processing sensitive data: " + data);
    }
}

