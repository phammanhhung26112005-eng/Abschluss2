package edu.kit.kastel.passwordmanager.model;
/**
 * Managers the current user session, including active vault and master password.
 * @author uoycg
 */
public class Session {
    private Vault activeVault;
    private String masterPassword;
    /**
     * Activates the session with vault and master password.
     * @param vault vault
     * @param masterPassword master password required to access the vault
     */
    public void activate(Vault vault, String masterPassword) {
        this.activeVault = vault;
        this.masterPassword = masterPassword;
    }
    /**
     * Deactivates the current session.
     */
    public void deactivate() { 
        this.activeVault = null;
        this.masterPassword = null;
    }
    /**
     * Checks wether a session is currently active.
     * @return true if a vault is active, false otherwise 
     */
    public boolean isActive() {
        return this.activeVault != null;
    }
    /**
     * Checks whether the session is active for a vault indentifier.
     * @param vaultId unique identifier of the vault
     * @return true if it active, false otherwise
     */
    public boolean isActive(String vaultId) {
        return this.activeVault != null && this.activeVault.getId().equals(vaultId);
    }
    /**
     * Gets the currently active vault.
     * @return acitve vault
     */
    public Vault getActiveVault() {
        return this.activeVault;
    }
    /**
     * Gets the master password of the active session.
     * @return master password, or null if no session is active
     */
    public String getMasterPassword() {
        return masterPassword;
    }
}
