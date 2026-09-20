package edu.kit.kastel.passwordmanager.model;

import edu.kit.kastel.passwordmanager.utils.DomainUtil;

import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
/**
 * Utility class for handling duplicate and password reuse warnings.
 * @author uoycg
 */
public final class Duplicate {
    /**
     * empty construcstor.
     */
    protected Duplicate() { }
    /**
     * Finds password reuse warnings across different root domains.
     * @param vault vault to inspect
     * @param masterPassword master password for decryption
     * @return a sorted list of warning
     */
    public List<String> findWarning(Vault vault, String masterPassword) {
        Map<String, List<String>> domainsByPassword = new LinkedHashMap<>();
        for (Credential credential : vault.getCredentials()) {
            String password = credential.decryptedPassword(masterPassword);
            domainsByPassword.computeIfAbsent(password, key -> new ArrayList<>())
                .add(credential.getDomain());
        }

        List<String> warnings = new ArrayList<>();
        for (List<String> domains : domainsByPassword.values()) {
            TreeSet<String> rootDomain = new TreeSet<>();
            for (String domain : domains) {
                rootDomain.add(DomainUtil.rootDomain(domain));
            }
            if (rootDomain.size() > 1) {
                warnings.add(String.join(" ", new TreeSet<>(domains)));
            }
        }
        warnings.sort(String::compareTo);
        return warnings;
    }
    /**
     * Merges true duplicate credentials.
     * @param vault vault 
     * @param masterPassword master password for decryption
     * @return number of merged credential
     */
    public int mergeDuplicates(Vault vault, String masterPassword) {
        Map<String, List<Credential>> groups = new LinkedHashMap<>();
        for (Credential credential : vault.getCredentials()) {
            String password = credential.decryptedPassword(masterPassword);
            String key = DomainUtil.rootDomain(credential.getDomain()) + "::" + credential.getAccount() + "::" + password;
            groups.computeIfAbsent(key, k ->  new ArrayList<>()).add(credential);
        }
        List<Credential> merged = new ArrayList<>();
        int mergedCount = 0;
        for (List<Credential> group : groups.values()) {
            if (group.size() >= 2) {
                List<String> domains = new ArrayList<>();
                for (Credential credential : group) {
                    domains.add(credential.getDomain());
                }
                String  mergedDomain = DomainUtil.longestCommonDomain(domains);
                Credential baseCredential = group.get(0);
                merged.add(new Credential(mergedDomain, baseCredential.getAccount(), baseCredential.getEncryptedPassword()));
                mergedCount += group.size();
            } else {
                merged.add(group.getFirst());
            }
        } 
        vault.getCredentials().clear();
        vault.getCredentials().addAll(merged);
        return mergedCount;       
    }


}
