package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.model.VaultManager;
/**
 * Implements quit command.
 * @author uoycg
 */
public final class QuitCommand extends Command {
    private static final String NAME = "quit";
    private static final String REGEX = "quit";
    /**
     * Creates new quit command.
     * @param commandHandler command handler
     * @param vaultManager vault manager
     */
    public QuitCommand(CommandHandler commandHandler, VaultManager vaultManager) {
        super(NAME, REGEX, commandHandler, vaultManager);
    }

    @Override 
    public void execute(String[] arguments) {
        cmHandler.quit();
    }
}
