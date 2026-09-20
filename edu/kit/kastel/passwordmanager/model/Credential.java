package edu.kit.kastel.passwordmanager.model;
import edu.kit.kastel.passwordmanager.crypto.CryptoUtil;
/**
 * Single set of accessdata: domain, account and password.
 * @author uoycg
 */
public class Credential {
    private String domain;
    private final String account;
    private byte[] encryptedPassword;
    /**
     * Creates a new credential.
     * @param domain domain
     * @param account  account name(non-empty)
     * @param password enrypted password(non-empty)
     */
    public Credential(String domain, String account, byte[] password) {
        this.domain = domain;
        this.account = account;
        this.encryptedPassword = password;
    }
    /**
     * Gets domain.
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }
    /**
     * Gets account name.
     * @return account name
     */
    public String getAccount() {
        return this.account;
    }
    /**
     * Gets password.
     * @return password.
     */
    public byte[] getEncryptedPassword() {
        return this.encryptedPassword;
    }
    /**
     * Sets domain.
     * @param domain
     */
    public void setDomain(String domain) {
        this.domain = domain;
    }
    /**
     * Sets encrypted password.
     * @param password
     */
    public void setEncryptedPassword(byte[] password) {
        this.encryptedPassword = password;
    }
    /**
     * decrypts the ecrypted password with master password.
     * @param masterPassword master password
     * @return decrypted plain-text password
     */
    public String decryptedPassword(String masterPassword) {
        return CryptoUtil.decrypt(encryptedPassword, masterPassword);
    }
    /**
     * converts the encrypted password into a Hex.
     * @return Hex representation of the ecrypted password.
     */
    public String encryptedPasswordToHex() {
        return CryptoUtil.toHex(encryptedPassword);
    }
}
