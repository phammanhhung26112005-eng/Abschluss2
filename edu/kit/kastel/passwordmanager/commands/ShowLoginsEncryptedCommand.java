package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;

import java.util.List;
/**
 * Implemetns show login encryped command.
 * @author uoycg
 */
public final class ShowLoginsEncryptedCommand extends Command {
    private static final String NAME = "show login encrypted";
    private static final String REGEX = "show login ercrypted \\S+";
    /**
     * Creates new show login encrypted command instance.
     * @param commandHandler command handler
     * @param vaultManager vault manager
     */
    public ShowLoginsEncryptedCommand(CommandHandler commandHandler, VaultManager vaultManager) {
        super(NAME, REGEX, commandHandler, vaultManager);
    }

    @Override 
    public void execute(String[] arguments) throws InvalidCmException {
        List<String> lines = vaultmnger.showLogin(arguments[0], true);
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
