package edu.kit.kastel.passwordmanager.model;

import edu.kit.kastel.passwordmanager.crypto.CryptoUtil;
import edu.kit.kastel.passwordmanager.crypto.PasswordGenerator;
import edu.kit.kastel.passwordmanager.crypto.DicewareGenerator;
import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.exceptions.InvalidInputFileException;
import edu.kit.kastel.passwordmanager.utils.DomainUtil;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Random;
/**
 * Manages the collection of password vaults and coordinates the active user session.
 * @author uoycg
 */
public final class VaultManager {
    private static final int MIN_PASSWORD_LENGTH = 12;
    private static final int MIN_PASSPHRASE_WORDS = 6;
    private final Map<String, Vault> vaults = new TreeMap<>();
    private final Session session = new Session();
    private final ImportAndExport importAndExport = new ImportAndExport();
    private final Duplicate duplicate = new Duplicate();
    private final DicewareGenerator diceware;
    /**
     * Creates new Vault manager instance.
     * @param diceware diceware used for creating passphrase
     */
    public VaultManager(DicewareGenerator diceware) {
        this.diceware = diceware;
    }
    /**
     * Gets current session instance.
     * @return active session
     */
    public Session getSession() {
        return session;
    }
    /**
     * Creates a new vault with indentifier and master password.
     * @param id unique identifier for the vault
     * @param password master password
     * @throws InvalidCmException if the ID or password is empty, of if the vault already exits 
     */
    public void createVault(String id, String password) throws InvalidCmException {
        if (id.isEmpty()) {
            throw new InvalidCmException("Error, vault name must not be empty.");
        }
        if (password.isEmpty()) {
            throw new InvalidCmException("Error, master password must not be empty.");
        }
        if (vaults.containsKey(id)) {
            throw new InvalidCmException("Error, vault already exits");
        }
        vaults.put(id, new Vault(id, CryptoUtil.sha256ToHex(password)));

    }
    /**
     * Destroys and removes an existing vault after verifying master password.
     * @param id identifier of the vault
     * @param password plain-text master password for verification
     * @throws InvalidCmException if vault does not exist or password is incorrect 
     */
    public void destroyVault(String id, String password) throws InvalidCmException {
        Vault vault = getVaultOrThrow(id);
        if (!vault.checkPassword(password)) {
            throw new InvalidCmException("Error, incorrect password.");
        }
        vaults.remove(id);
        if (session.isActive()) {
            session.deactivate();
        }
    }
   
    private Vault getVaultOrThrow(String id) throws InvalidCmException {
        Vault vault = vaults.get(id);
        if (vault == null) {
            throw new InvalidCmException("Error, vault doest not exits.");
        }
        return vault;
    }
    /**
     * Gets the master password hash of vault.
     * @param id identifier of vault
     * @return master password hash
     * @throws InvalidCmException if vault does not exist
     */
    public String showMSPassword(String id) throws InvalidCmException {
        return getVaultOrThrow(id).getMasterPassword();
    }
    /**
     * Activates session for vault after verifying master password.
     * @param id identifier
     * @param password master password for verifaication
     * @throws InvalidCmException if the vault does not exist or password is incorrect
     */
    public void activate(String id, String password) throws InvalidCmException {
        Vault vault = getVaultOrThrow(id);
        if (!vault.checkPassword(password)) {
            throw new InvalidCmException("Error, incorrect password.");

        }
        session.activate(vault, password);
    }
    /**
     * Deactives current session.
     * @param id identifier of vault
     * @throws InvalidCmException if vault does not exist or is not active
     */
    public void deactive(String id) throws InvalidCmException {
        if (!vaults.containsKey(id)) {
            throw new InvalidCmException("Error, vault does not exist.");
        }
        if (!session.isActive(id)) {
            throw new InvalidCmException("Error, vault is not active.");
        }
        session.deactivate();
    }
    /**
     * Gets list of all vault identifier.
     * @return list of vault IDs
     */
    public List<String> listVaultIds() {
        return new ArrayList<>(vaults.keySet());
    }
    /**
     * Gets currently active vault.
     * @return active vault 
     * @throws InvalidCmException if no vault is active
     */
    public Vault requireActiveVault() throws InvalidCmException {
        if (!session.isActive()) {
            throw new InvalidCmException("Error, no vautl is active");
        }
        return session.getActiveVault();
    }
    /**
     * Creates and adds new login credential to active vault.
     * @param domain domain 
     * @param account account username
     * @param password password to enrypt and store
     * @throws InvalidCmException
     */
    public void createLogin(String domain, String account, String password) throws InvalidCmException {
        Vault vault = requireActiveVault();
        if (!DomainUtil.isValid(domain)) {
            throw new InvalidCmException("Error, invalid domain.");
        }   
        if (account.isEmpty()) {
            throw new InvalidCmException("Error, account name is empty.");
        }
        if (password.isEmpty()) {
            throw new InvalidCmException("Error, password is empty.");
        }
        byte[] encrypted = CryptoUtil.encrypt(account, session.getMasterPassword());
        vault.getCredentials().add(new Credential(domain, account, encrypted));
    }
    /**
     * Returns sorted list of all unique login domains in active vault.
     * @return sorted list of domain
     * @throws InvalidCmException if no active vault is present
     */
    public List<String> listLoginDomains() throws InvalidCmException {
        Vault vault = requireActiveVault();
        List<String> domains = new ArrayList<>();
        for (Credential credential : vault.getCredentials()) {
            domains.add(credential.getDomain());
        }
        domains.sort(String::compareTo);
        return domains;
    }
    /**
     * Retrieves credentials matching a specified domain, either encrypted or decrypted.
     * @param domain domain
     * @param encrypted true for encrypted password hex, false for plaintext
     * @return list of formmatted credential strings matching the domain
     * @throws InvalidCmException If domain is invalid or no matching
     */
    public List<String> showLogin(String domain, boolean encrypted) throws InvalidCmException {
        Vault vault = requireActiveVault();
        List<String> chain = DomainUtil.candidateChain(domain);
        if (chain.isEmpty()) {
            throw new InvalidCmException("Error, invalid domain");
        }
        for (String candidate : chain) {
            List<Credential> matchesList = new ArrayList<>();
            for (Credential credential : vault.getCredentials()) {
                if (credential.getDomain().equals(candidate)) {
                    matchesList.add(credential);
                }
            }
            if (!matchesList.isEmpty()) {
                matchesList.sort(Comparator.comparing(Credential::getAccount)
                    .thenComparing(credential -> credential.decryptedPassword(session.getMasterPassword())));
                List<String> lines = new ArrayList<>();
                for (Credential credential : matchesList) {
                    String  passwordPart = encrypted 
                        ? credential.encryptedPasswordToHex()
                        : credential.decryptedPassword(session.getMasterPassword());
                    lines.add(candidate + " " + credential.getAccount() + " " + passwordPart);
                }
                return lines;
            }
        }
        throw new InvalidCmException("Error, no matching login found.");
    }
    /**
     * Finds warning within active vault.
     * @return list of warning messages
     * @throws InvalidCmException if no active vault is present
     */
    public List<String> findWarning() throws InvalidCmException {
        Vault vault = requireActiveVault();
        return duplicate.findWarning(vault, session.getMasterPassword());
    }
    /**
     * Merges duplicate credentials within active vault.
     * @return number of merged or removed duplicates
     * @throws InvalidCmException if no active vault is present
     */
    public int mergeDuplicate() throws InvalidCmException {
        Vault vault = requireActiveVault();
        return duplicate.mergeDuplicates(vault, session.getMasterPassword());
    }
    /**
     * Reads raw lines from import file path.
     * @param path path to read
     * @return list of raw strings read from the file
     * @throws InvalidCmException if file could not be read or no active vault is present
     */
    public List<String> readImportFromFile(String path) throws InvalidCmException {
        requireActiveVault();
        try {
            return importAndExport.readRawLines(Paths.get(path));
        } catch (IOException e) {
            throw new InvalidCmException("Error, could not read file.");
        }
    }
    /**
     * Imports raw credential lines into active vault.
     * @param rawLines list of raw lines
     * @throws InvalidCmException if import data or format is invalid
     */
    public void applyImport(List<String> rawLines) throws InvalidCmException {
        Vault vault = requireActiveVault();
        try {
            importAndExport.importInto(vault, session.getMasterPassword(), rawLines);
        } catch (InvalidInputFileException e) {
            throw new InvalidCmException("Error, " + e.getMessage());
        }
    }
    /**
     * Checks wether active vault contains login credentials.
     * @return true if at least one credential exists, false otherwise
     * @throws InvalidCmException if no active vault is present
     */  
    public boolean hasLogin() throws InvalidCmException {
        return !requireActiveVault().getCredentials().isEmpty();
    }
    /**
     * Exports all vault credentials to a specified file path.
     * @param path file path for export
     * @throws InvalidCmException if file could not be written or no active vault
     */
    public void exportLogins(String path) throws InvalidCmException {
        Vault vault = requireActiveVault();
        try {
            importAndExport.export(vault, session.getMasterPassword(), Paths.get(path));
        } catch (IOException e) {
            throw new InvalidCmException("Error, could not write file.");
        }
    }
    /**
     * Generates a random secure password.
     * @param length length of password
     * @param seed random seed
     * @return generated password string
     * @throws InvalidCmException if length is less than minimum
     */
    public String generatePassword(int length, Long seed) throws InvalidCmException {
        if (length < MIN_PASSWORD_LENGTH) {
            throw new InvalidCmException("Error, password length can not be lees than " + MIN_PASSWORD_LENGTH);
        }
        Random random = new Random(seed);
        return PasswordGenerator.generate(length, random);
    }
    /**
     * Generates a random diceware passphrase.
     * @param wordCount number of words in passphrase
     * @param seed random seed
     * @return generated passphrase string
     * @throws InvalidCmException if the word count is less than minimum
     */
    public String generatePassphrase(int wordCount, Long seed) throws InvalidCmException {
        if (wordCount < MIN_PASSPHRASE_WORDS) {
            throw new InvalidCmException("Error, passphrase length can not be less than " + MIN_PASSPHRASE_WORDS);
        }
        Random random = new Random(seed);
        return diceware.generatePassphrase(wordCount, random);
    }
}

