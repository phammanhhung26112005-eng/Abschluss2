package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
/**
 * Manages and process input commands.
 * @author uoycg
 */
public class CommandHandler {
    private static final String COMMAND_DELIMITER_REGEX = "\\s+";
    private static final String COMMAND_DELIMITER_REPLACEMENT = " ";
    private static final String EMPTY_COMMAND_ERROR = "Error, empty command.";
    private static final String COMMAND_NOT_FOUND_ERROR = "Error, unknow command.";

    private final Map<String, Command> commands;
    private final VaultManager vautlManager;
    private final Scanner scanner;
    private boolean running = false;
    /**
     * Creates new command handler.
     * @param vaultManager vault manager instance
     */
    public CommandHandler(VaultManager vaultManager) {
        this.vautlManager = vaultManager;
        this.commands = new LinkedHashMap<>();
        this.scanner = new Scanner(System.in);
        this.initCommands();  
    }
    /**
     * Starts processing user input from input scanner.
     */
    public void handleUserInput() {
        this.running = true;
        while (running && scanner.hasNextLine()) {
            executeCommand(scanner.nextLine());
        } 
    }
    /**
     * Stops command handler execution loop.
     */
    public void quit() {
        this.running = false;
    }
    /**
     * Checks whether command handler is currently running.
     * @return true if running, false otherwise
     */
    public boolean isRunning() {
        return this.running;
    }
    /**
     * Parses and executes a single commnad input string.
     * @param input raw input string 
     * @return true if command executed successfully, false otherwise
     */
    public boolean executeCommand(String input) {
        String strippedInput = input.strip().replaceAll(COMMAND_DELIMITER_REGEX, COMMAND_DELIMITER_REPLACEMENT);
        if (strippedInput.isEmpty()) {
            System.out.println(EMPTY_COMMAND_ERROR);
            return false;
        }
        String[] splitCommand = strippedInput.split(COMMAND_DELIMITER_REGEX);

        for (Command command : commands.values()) {
            if (strippedInput.matches(command.getCmRegex())) {
                int wordCount = command.getCmName().split(COMMAND_DELIMITER_REGEX).length;
                String[] commandArguments = Arrays.copyOfRange(splitCommand, wordCount, splitCommand.length);
                try {
                    command.execute(commandArguments);
                    return true;
                } catch (InvalidCmException e) {
                    System.err.println("Error, " + e.getMessage());
                    return false;
                }
            }
        }
        System.err.println(COMMAND_NOT_FOUND_ERROR);
        return false;
    }

    private void initCommands() {
        addCommand(new QuitCommand(this, vautlManager));
        addCommand(new CreateVaultCommand(this, vautlManager));
        addCommand(new CreatLoginCommand(this, vautlManager));
        addCommand(new ListVaultsCommand(this, vautlManager));
        addCommand(new ListLoginsCommand(this, vautlManager));
        addCommand(new ActiveCommand(this, vautlManager));
        addCommand(new DeactivateCommand(this, vautlManager));
        addCommand(new DestroyVaultCommand(this, vautlManager));
        addCommand(new ExportCommand(this, vautlManager));
        addCommand(new GeneratePassphraseCommand(this, vautlManager));
        addCommand(new GeneratePasswordCommand(this, vautlManager));
        addCommand(new ImportCommand(this, vautlManager));
        addCommand(new MergeDuplicateCommand(this, vautlManager));
        addCommand(new ShowLoginsCommand(this, vautlManager));
        addCommand(new ShowLoginsEncryptedCommand(this, vautlManager));
        addCommand(new ShowMasterCommand(this, vautlManager));
        addCommand(new ShowWarningCommand(this, vautlManager));
        

    }

    private void addCommand(Command cmd) {
        this.commands.put(cmd.getCmName(), cmd);
    } 
}