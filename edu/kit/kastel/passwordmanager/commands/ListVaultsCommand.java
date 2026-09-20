package edu.kit.kastel.passwordmanager.commands;


import edu.kit.kastel.passwordmanager.model.VaultManager;

import java.util.List;
/**
 * Implements list vault command.
 * @author uoycg
 */
public class ListVaultsCommand extends Command {
    private static final String NAME = "list vaults";
    private static final String REGEX = "list vaults";
    /**
     * Creates new list vault command instance.
     * @param commandHandler command handler
     * @param vaultManager vault manager
     */
    public ListVaultsCommand(CommandHandler commandHandler, VaultManager vaultManager) {
        super(NAME, REGEX, commandHandler, vaultManager);
    }

    @Override 
    public void execute(String[] arguments) {
        List<String> ids = vaultmnger.listVaultIds();
        if (ids.isEmpty()) {
            System.err.println("There are no vaults");
            return;
        }
        for (String id : ids) {
            System.out.println(id);
        }
    }
}
