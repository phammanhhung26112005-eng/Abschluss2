package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;
/**
 * Implements create vault command.
 * @author uoycg
 */
public final class CreateVaultCommand extends Command {
    private static final String NAME = "create vault";
    private static final String REGEX = "create vault \\S+ .+";
    /**
     * creates create vault command instace.
     * @param cmHandler command handler
     * @param vaultMnger vault manager
     */
    public CreateVaultCommand(CommandHandler cmHandler, VaultManager vaultMnger) {
        super(NAME, REGEX, cmHandler, vaultMnger);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCmException {
        String id = commandArguments[0];
        String password = joinFrom(commandArguments, 1);
        vaultmnger.createVault(id, password);
    }
}