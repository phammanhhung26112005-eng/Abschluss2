package edu.kit.kastel.passwordmanager.crypto;

import java.util.Random;
/**
 * Utility for generating secure random passwords.
 * @author uoycg
 */
public final class PasswordGenerator {
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";
    private static final String CHARSET = LOWER + UPPER + DIGITS + SPECIAL;

    private PasswordGenerator() { }
    /**
     * Generates random password.
     * @param length length of the password
     * @param random number generator
     * @return password string containing all chracter classes
     */
    public static String generate(int length, Random random) {
        while (true) {
            StringBuilder builder = new StringBuilder(length);
            for (int i = 0; i < length; i++) {
                builder.append(CHARSET.charAt(random.nextInt(CHARSET.length())));
            }
            String candidate = builder.toString();
            if (containsAllCharacterClasses(candidate)) {
                return candidate;
            }
        }
    }

    private static boolean containsAllCharacterClasses(String candidate) {
        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigits = false;
        boolean hasSpecail = false;

        for (int i = 0; i < candidate.length(); i++) {
            char c = candidate.charAt(i);
            if (LOWER.indexOf(c) >= 0) {
                hasLower = true;
            }
            if (UPPER.indexOf(c) >= 0) {
                hasUpper = true;
            }
            if (DIGITS.indexOf(c) >= 0) {
                hasDigits = true;
            }
            if (SPECIAL.indexOf(c) >= 0) {
                hasSpecail = true;
            }

        }
        return hasDigits && hasLower && hasSpecail && hasUpper; 
    }
}
