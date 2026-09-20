package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.model.VaultManager;
import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
/**
 * Implements merge duplicate command.
 * @author uoycg
 */
public final class MergeDuplicateCommand extends Command {
    private static final String NAME = "merge duplicates";
    private static final String REGEX = "merge duplicates";
    /**
     * Creates new merge duplicate command instance.
     * @param commandHandler command handler
     * @param vaultManager vault manager
     */
    public MergeDuplicateCommand(CommandHandler commandHandler, VaultManager vaultManager) {
        super(NAME, REGEX, commandHandler, vaultManager);
    }

    @Override 
    public void execute(String[] arguments) throws InvalidCmException {
        int mergedCount = vaultmnger.mergeDuplicate();
        if (mergedCount == 0) {
            System.err.println("There are no duplicates");
        } else {
            System.out.println("Merged" + mergedCount + " duplicates");
        }
    }
}
