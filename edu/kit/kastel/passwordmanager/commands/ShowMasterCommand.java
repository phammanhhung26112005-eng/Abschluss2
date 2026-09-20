package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;

/**
 * Implements show master command.
 * @author uoycg
 */
public final class ShowMasterCommand extends Command {
    private static final String NAME = "show master";
    private static final String REGEX = "show master \\S+";
    /**
     * Creates new show master command instance. 
     * @param commandHandler command handler 
     * @param vaultManager vault manager
     */
    public ShowMasterCommand(CommandHandler commandHandler, VaultManager vaultManager) {
        super(NAME, REGEX, commandHandler, vaultManager);
    }

    @Override 
    public void execute(String[] arguments) throws InvalidCmException {
        System.out.println(vaultmnger.showMSPassword(arguments[0]));
    }
}
