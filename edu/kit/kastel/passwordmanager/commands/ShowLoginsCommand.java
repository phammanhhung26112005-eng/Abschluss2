package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;

import java.util.List;

/**
 * Implements show logins command.
 * @author uoycg
 */
public final class ShowLoginsCommand extends Command {
    private static final String NAME = "show login";
    private static final String REGEX = "show login \\S+";
    /**
     * Creates new show logins command instance.
     * @param commandHandler command handler
     * @param vaultManager vault manager
     */
    public ShowLoginsCommand(CommandHandler commandHandler, VaultManager vaultManager) {
        super(NAME, REGEX, commandHandler, vaultManager);
    }

    @Override 
    public void execute(String[] arguments) throws InvalidCmException {
        List<String> lines = vaultmnger.showLogin(arguments[0], false);
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
