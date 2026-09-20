package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;
/**
 * Implements deactivate command.
 * @author uoycg
 */
public class DeactivateCommand extends Command {
    private static final String NAME = "deactivate";
    private static final String REGEX = "deactivate \\S+";
    /**
     * Creates new deactivate command instance.
     * @param cmHandler command handler
     * @param vaultMnger vault manager
     */
    public DeactivateCommand(CommandHandler cmHandler, VaultManager vaultMnger) {
        super(NAME, REGEX, cmHandler, vaultMnger);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCmException {
        vaultmnger.deactive(commandArguments[0]);
    }
}
