package edu.kit.kastel.passwordmanager.utils;


/**
 * Utility class providing helper methode.
 * @author uocyg
 */
public final class ArgumentUtil {
    private ArgumentUtil() { }
    /**
     * Joins array of string tokens into a single space-separated string, starting from a specified index.
     * @param tokens array of string tokens
     * @param start starting index in tokens array
     * @return single string containing joined tokens separated by space
     */
    public static String join(String[] tokens, int start) {
        StringBuilder builder = new StringBuilder();
        for (int i = start; i < tokens.length; i++) {
            if (!builder.isEmpty()) {
                builder.append(' ');
            }
            builder.append(tokens[i]);
        }
        return builder.toString();
    }
}
