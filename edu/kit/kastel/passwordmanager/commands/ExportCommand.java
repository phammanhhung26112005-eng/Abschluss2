package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;
/**
 * Implements export command.
 * @author uoycg
 */
public final class ExportCommand extends Command {
    private static final String NAME = "export";
    private static final String REGEX = "export .+";
    /**
     * Creates new export command instance.
     * @param cmHandler command handler
     * @param vaultMnger vault manager
     */
    public ExportCommand(CommandHandler cmHandler, VaultManager vaultMnger) {
        super(NAME, REGEX, cmHandler, vaultMnger);
    }

    @Override
    public void execute(String[] commandArguments) throws InvalidCmException {
        String path = joinFrom(commandArguments, 0);
        if (!vaultmnger.hasLogin()) {
            System.err.println("There are no logins.");
            return;
        }
        vaultmnger.exportLogins(path);
        System.out.println("Exported logins to " + path);
    }
}