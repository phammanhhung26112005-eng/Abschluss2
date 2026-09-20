package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;

import java.util.List;
/**
 * Implements list logins command.
 * @author uoycg
 */
public final class ListLoginsCommand extends Command {
    private static final String NAME = "list logins";
    private static final String REGEX = "list logins";
    /**
     * Creates new list login command instance.
     * @param commandHandler command handler
     * @param vaultManager vault manager
     */
    public ListLoginsCommand(CommandHandler commandHandler, VaultManager vaultManager) {
        super(NAME, REGEX, commandHandler, vaultManager);
    }

    @Override
    public void execute(String[] arguments) throws InvalidCmException {
        List<String> domains = vaultmnger.listLoginDomains();
        if (domains.isEmpty()) {
            System.err.println("There is no logins");
            return;
        }
        for (String domain : domains) {
            System.out.println(domain);
        }
    }
}
