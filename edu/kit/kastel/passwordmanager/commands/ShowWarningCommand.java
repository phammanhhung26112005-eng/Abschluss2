package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;

import java.util.List;

/**
 * Implements show warning command.
 * @author uoycg
 */
public final class ShowWarningCommand extends Command {
    private static final String NAME = "show warnings";
    private static final String REGEX = "show warnings";
    /**
     * Creates new show warning command instance.
     * @param commandHandler command handler
     * @param vaultManager vault manager
     */
    public ShowWarningCommand(CommandHandler commandHandler, VaultManager vaultManager) {
        super(NAME, REGEX, commandHandler, vaultManager);
    }

    @Override 
    public void execute(String[] arguments) throws InvalidCmException {
        List<String> warnings = vaultmnger.findWarning();
        if (warnings.isEmpty()) {
            System.err.println("there are no warining.");
            return;
        }
        for (String warning : warnings) {
            System.out.println(warning);
        }
    }
    
}
