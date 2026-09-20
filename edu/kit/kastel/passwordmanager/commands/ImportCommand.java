package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;

import java.util.List;
/**
 * Implements import command.
 * @author uoycg
 */
public final class ImportCommand extends Command {
    private static final String NAME = "import";
    private static final String REGEX = "import .+";
    /**
     * Creates new import command.
     * @param cmHanlder comman handler
     * @param vaultManager vault manager
     */
    public ImportCommand(CommandHandler cmHanlder, VaultManager vaultManager) {
        super(NAME, REGEX, cmHanlder, vaultManager);
    }

    @Override
    public void execute(String[] arguments) throws InvalidCmException {
        String path = joinFrom(arguments, 0);
        List<String> rawLines = vaultmnger.readImportFromFile(path);
        for (String line : rawLines) {
            System.out.println(line);
        }
        vaultmnger.applyImport(rawLines);
    }
}
