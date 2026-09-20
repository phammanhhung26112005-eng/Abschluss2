package edu.kit.kastel.passwordmanager.crypto;

import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
/**
 * Utility class for cryptographic operations.
 * including :
 * - SHA-256 hasing
 * - custom stream cipher encryption/decryption with master password
 * CryptoUtil
 * @author uoycg
 */
public final class CryptoUtil {
    private static final int BLOCK_SIZE = 32;

    private CryptoUtil() { }
    /**
     * Computes the SHA-256 hash of input.
     * @param input string to hash
     * @return SHA-256 hash as a a byte array
     * @throws IllegalStateException if the SHA-256 algorithm is not available
     */
    public static byte[] sha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return digest.digest(input.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("ERROR, SHA-256 is not available");
        }
    }
    /**
     * Computes the SHA-256 hash of input and return to hexadecimal string.
     * @param input string to hash
     * @return the hexadecimal representation of the hash
     */
    public static String sha256ToHex(String input) {
        return toHex(sha256(input));
    }
    /**
     * Converts a byte array into a hexadecimal string.
     * @param bytes byte array to covert
     * @return hexadecimal string reperesentation
     */
    public static String toHex(byte[] bytes) {
        StringBuilder builder = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            builder.append(String.format("%02x", b));
        }
        return builder.toString();
    }
    /**
     * Encrypts plain text with master password.
     * @param plainText text to encrypt
     * @param masterPassword    master password used for encryption
     * @return encrypted data as a byte array
     */
    public static byte[] encrypt(String plainText, String masterPassword) {
        byte[] data = plainText.getBytes(StandardCharsets.UTF_8);
        byte[] key = keyStream(masterPassword, data.length);
        return xor(data, key);
    }
    /**
     * Decrypts cipher text with master password.
     * @param cipherText encrypted data as a byte array
     * @param masterPassword master password used for decryption
     * @return decrypted plain text string
     */
    public static String decrypt(byte[] cipherText, String masterPassword) {
        byte[] key = keyStream(masterPassword, cipherText.length);
        byte[] plain = xor(cipherText, key);
        return new String(plain, StandardCharsets.UTF_8);
    } 
    /**
     * Generates a key strem of a length based on the master password.
     * @param masterPassword master passwordj to derive the key stream
     * @param length length of the key stream in bytes
     * @return generated key stram as a byte array
     */
    private static byte[] keyStream(String masterPassword, int length) {
        int blockCount = (length + BLOCK_SIZE - 1) / BLOCK_SIZE;
        byte[] stream = new byte[blockCount * BLOCK_SIZE];
        for (int i = 1; i <= blockCount; i++) {
            byte[] block = sha256(masterPassword + i);
            System.arraycopy(block, 0, stream, (i - 1) * BLOCK_SIZE, BLOCK_SIZE);
        }
        return Arrays.copyOf(stream, length);
    }
    /**
     * Performs a XOR operation between data array and key array.
     * @param data data byte array to be processed
     * @param key key byte array used for XOR operation
     * @return  resulting byte array after XOR operation
     */
    private static byte[] xor(byte[] data, byte[] key) {
        byte[] result = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = (byte) (data[i] ^ key[i]);
        }
        return result;
    }
    
}
