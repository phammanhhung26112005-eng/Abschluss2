package edu.kit.kastel.passwordmanager.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
/**
 * Utility class providing helper methode.
 * @author uoycg
 */
public final class DomainUtil {
    private static final Pattern DOMAIN_PATTERN = Pattern.compile("[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+");

    private DomainUtil() { }
    /**
     * Checks whether domain string is valid according to domain pattern.
     * @param domain domain string to validate
     * @return true if domain is not null and matches pattern
     */
    public static boolean isValid(String domain) {
        return domain != null && DOMAIN_PATTERN.matcher(domain).matches();
    }
    /**
     * Extracts the root domain.
     * @param domain domain string to process
     * @return the root domain
     */
    public static String rootDomain(String domain) {
        String[] labels = domain.split("\\.");
        if (labels.length < 2) {
            return domain;
        }
        return labels[labels.length - 2] + "." + labels[labels.length - 1];
    }
    /**
     * Generates a list of candidate domain chains.
     * @param domain domain string to generate candidate for
     * @return a lsit of condidate domain strings, or empty if domain is invalid
     */
    public static List<String> candidateChain(String domain) {
        List<String> result = new ArrayList<>();
        if (!isValid(domain)) {
            return result;
        }

        String[] labels = domain.split("\\.");
        for (int i = 0; i < labels.length - 2; i++) {
            StringBuilder builder = new StringBuilder();
            for (int j = i; i < labels.length; j++) {
                if (!builder.isEmpty()) {
                    builder.append('.');
                }
                builder.append(labels[j]);
            }
            result.add(builder.toString());
        }
        return result;
    }
    /**
     * Finds the longest common suffix domain.
     * @param domains list domain strings
     * @return longest common domain suffix, empty if none
     */
    public static String longestCommonDomain(List<String> domains) {
        String[][] labelSets = new String[domains.size()][];
        int minLength = Integer.MAX_VALUE;
        for (int i = 0; i < domains.size(); i++) {
            labelSets[i] = domains.get(i).split("\\.");
            minLength = Math.min(minLength, labelSets[i].length);
        }

        int commonLength = 0;
        for (int pos = 1; pos <= minLength; pos++) {
            String label = labelSets[0][labelSets[0].length - pos];
            boolean isMatch = true;
            for (String[] labels : labelSets) {
                if (!labels[labels.length - pos].equalsIgnoreCase(label)) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                break;
            }
            commonLength = pos;
        }

        String[] base = labelSets[0];
        StringBuilder builder = new StringBuilder();
        for (int i = base.length - commonLength; i < base.length; i++) {
            if (!builder.isEmpty()) {
                builder.append('.');
            }
            builder.append(base[i]);
        }
        return builder.toString();
    }
}
