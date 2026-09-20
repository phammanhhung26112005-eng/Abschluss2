package edu.kit.kastel.passwordmanager.model;

import edu.kit.kastel.passwordmanager.crypto.CryptoUtil;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents a password vault that securely stores credentials.
 * @author uoycg
 */
public class Vault {
    private final String id;
    private final String masterPasswordHash;
    private final List<Credential> credentials = new ArrayList<>();
    /**
     * Creates new vault.
     * @param id
     * @param masterPasswordHash
     */
    public Vault(String id, String masterPasswordHash) {
        this.id = id;
        this.masterPasswordHash = masterPasswordHash;
    }
    /**
     * Gets unique identifier of vault.
     * @return vautl ID
     */
    public String getId() {
        return id;
    }
    /**
     * Gets hash of master password.
     * @return master password hash
     */
    public String getMasterPassword() {
        return this.masterPasswordHash;
    }
    /**
     * Gets list of credential.
     * @return list of credentials
     */
    public List<Credential> getCredentials() {
        return credentials;
    }
    /**
     * Verifies if the provided password matches the mater password.
     * @param password password to check
     * @return true if password is correct, false otherwise
     */
    public boolean checkPassword(String password) {
        return masterPasswordHash.equals(CryptoUtil.sha256ToHex(password));
    }
}
