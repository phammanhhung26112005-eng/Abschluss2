package edu.kit.kastel.passwordmanager.exceptions;
/**
 * Thrown indicate that an input file is invalid or cannot be processed correctly.
 * @author uoycg
 */
public class InvalidInputFileException extends Exception {
    private static final long serialVersionUID = 1L;
    /**
     * Creates new InvalidInputFileExeption with detail message.
     * @param message
     */
    public InvalidInputFileException(String message) {
        super(message);
    }
}
