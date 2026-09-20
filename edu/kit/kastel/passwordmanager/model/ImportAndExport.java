package edu.kit.kastel.passwordmanager.model;

import edu.kit.kastel.passwordmanager.crypto.CryptoUtil;
import edu.kit.kastel.passwordmanager.exceptions.InvalidInputFileException;
import edu.kit.kastel.passwordmanager.utils.DomainUtil;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.IOException;
/**
 * Utility class for handling import and export of vault data.
 * @author uoycg
 */
public final class ImportAndExport {
    private static final Pattern LINE_PATTERN = 
        Pattern.compile("^\"([^\"]*)\",\"([^\"]*)\",\"([^\"]*)\"$");
    /**
     * empty constructor.
     */
    protected ImportAndExport() { }
    /**
     * Reads raw text lines form the file path, handling newline characters.
     * @param path path of the file
     * @return list of raw text lines
     * @throws IOException an I/O error occurs while reading the file
     */
    public List<String> readRawLines(Path path) throws IOException {
        String fileContent = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
        List<String> lines = new ArrayList<>();
        for (String part : fileContent.split("\n", -1)) {
            lines.add(part.endsWith("\r") ? part.substring(0, part.length() - 1) : part);
        }
        if (!lines.isEmpty() && lines.get(lines.size() - 1).isEmpty()) {
            lines.remove(lines.size() - 1);
        }
        return lines;
    }
    /**
     * Import credentials from raw lines into the vault and validating formats.
     * @param vault vault 
     * @param masterPassWord master password
     * @param rawLines list of raw text lines 
     * @throws InvalidInputFileException if file format, domain, account, or password is invalid
     */
    public void importInto(Vault vault, String masterPassWord, List<String> rawLines) throws InvalidInputFileException {
        List<Credential> parsed = new ArrayList<>();
        for (String line : rawLines) {
            if (line.isEmpty()) {
                continue;
            }
            Matcher matcher = LINE_PATTERN.matcher(line);
            if (!matcher.matches()) {
                throw new InvalidInputFileException("ERROR, invalid password file format");
            }
            String domain = matcher.group(1);
            String account = matcher.group(2);
            String password = matcher.group(3);
            if (!DomainUtil.isValid(domain)) {
                throw new InvalidInputFileException("ERROR, invalid domain");
            }
            if (account.isEmpty()) {
                throw new InvalidInputFileException("ERROR, account name must not be empty");
            }
            if (password.isEmpty()) {
                throw new InvalidInputFileException("ERROR, password must not be empty");
            }
            parsed.add(new Credential(domain, account, CryptoUtil.encrypt(password, masterPassWord)));
        }
        vault.getCredentials().addAll(parsed);
    }
    /**
     * Exports sorted credentials form the vaults to the file path.
     * @param vault vault
     * @param masterPassword master password
     * @param path file path
     * @throws IOException if an I/O error occurs while writing to the file
     */
    public void export(Vault vault, String masterPassword, Path path) throws IOException {
        List<Credential> sorted = new ArrayList<>(vault.getCredentials());
        sorted.sort(Comparator.comparing(Credential::getDomain).thenComparing(Credential::getAccount)
            .thenComparing(credential -> credential.decryptedPassword(masterPassword)));
        StringBuilder builder = new StringBuilder();
        for (Credential credential : sorted) {
            builder.append('"').append(credential.getDomain()).append("\", \"")
                .append(credential.getAccount()).append("\", \"")
                .append(credential.decryptedPassword(masterPassword)).append("\", \"");
        }
        Files.write(path, builder.toString().getBytes(StandardCharsets.UTF_8));
    }
}
