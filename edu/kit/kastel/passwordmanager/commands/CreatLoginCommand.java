package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.model.VaultManager;
import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
/**
 * Implements create Login-command.
 * @author uoycg
 */
public final class CreatLoginCommand extends Command {
    private static final String NAME = "create login";
    private static final String REGEX = "create login \\S+ \\S+ .+";
    /**
     * creates create login command object.
     * @param cmHandler command handler
     * @param vaultMnger vault manager
     */
    public CreatLoginCommand(CommandHandler cmHandler, VaultManager vaultMnger) {
        super(NAME, REGEX, cmHandler, vaultMnger);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCmException {
        String domain = commandArguments[0];
        String account = commandArguments[1];
        String password = joinFrom(commandArguments, 2);
        vaultmnger.createLogin(domain, account, password);
    }
}
