package edu.kit.kastel.passwordmanager.exceptions;
/** 
 * Throws to indicate that a user is invalid, malformed, or can not execute.
 * @author uoycg
 */
public class InvalidCmException extends Exception {
    private static final long serialVersionUID = 1L;
    /**
     * Creates new InvalidCmExeption.
     * @param message detail error message
     */
    public InvalidCmException(String message) {
        super(message);
    }
}