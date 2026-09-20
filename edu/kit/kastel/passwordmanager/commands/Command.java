package edu.kit.kastel.passwordmanager.commands;

import edu.kit.kastel.passwordmanager.exceptions.InvalidCmException;
import edu.kit.kastel.passwordmanager.model.VaultManager;
import edu.kit.kastel.passwordmanager.utils.ArgumentUtil;
/**
 * Abstract class representing a command.
 * @author uoycg
 */
public abstract class Command {
    private static final String INVALID_FORMAT_MESSAGE = "ERROR, invalid arguments format";
    /**
     * command handler instance.
     */
    protected final CommandHandler cmHandler;
    /**
     * vault manager instance.
     */
    protected final VaultManager vaultmnger;

    private final String commandName;
    private final String commandRegex;
    /**
     * Creates new Command.
     * @param commandName
     * @param commandRegex
     * @param cmHandler
     * @param vaultMnger
     */
    protected Command(String commandName, String commandRegex, CommandHandler cmHandler, VaultManager vaultMnger) {
        this.commandName = commandName;
        this.commandRegex = commandRegex;
        this.cmHandler = cmHandler;
        this.vaultmnger = vaultMnger;
    }
    /**
     * get command name.
     * @return command name
     */
    public final String getCmName() {
        return this.commandName;
    }
    /**
     * get command regex.
     * @return command regex
     */
    public final String getCmRegex() {
        return this.commandRegex;
    }
    /**
     * Executes command with given arguments.
     * @param cmArguments command arguments
     * @throws InvalidCmException if arguments are invalid
     */
    public abstract void execute(String[] cmArguments) throws InvalidCmException;
    /**
     * Validates and parses a string into a integer.
     * @param value string to validate
     * @return integer value
     * @throws InvalidCmException if string is invalid integer
     */
    protected final int validateInteger(String value) throws InvalidCmException {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new InvalidCmException(INVALID_FORMAT_MESSAGE);
        }
    }
    /**
     * Validates and parses string into long.
     * @param seed seed string to validate
     * @return  long value
     * @throws InvalidCmException if string is invalid long
     */
    protected final long validateSeed(String seed) throws InvalidCmException {
        try {
            return Long.parseLong(seed);
        } catch (NumberFormatException e) {
            throw new InvalidCmException(INVALID_FORMAT_MESSAGE);
        }
    }
    /**
     * Joins string tokens starting from specified index.
     * @param tokens array of string tokens
     * @param start starting index
     * @return joined string
     */
    protected final String joinFrom(String[] tokens, int start) {
        return ArgumentUtil.join(tokens, start);
    }
}
