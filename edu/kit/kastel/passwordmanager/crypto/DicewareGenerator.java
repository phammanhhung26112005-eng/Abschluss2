package edu.kit.kastel.passwordmanager.crypto;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
/**
 * Implements the Diceware for gerating secure passphrases.
 * @author uoycg
 */
public final class DicewareGenerator {
    private static final int DICE_AMOUNT = 5;
    private static final int DIE_FACES = 6;

    private final Map<String, String> codeToWord = new HashMap<>();
    /**
     * Creates a new Diceware generator.
     * @param path
     * @throws IOException
     */
    public DicewareGenerator(Path path) throws IOException {
        for (String line : Files.readAllLines(path)) {
            String[] parts = line.trim().split("\\s+");
            codeToWord.put(parts[0], parts[1]);
        }
    }
    /**
     * Gets the word corresponding to dice code.
     * @param code dice code
     * @return matching word, or null if the code is not found
     */
    public String wordForCode(String code) {
        return codeToWord.get(code);
    }
    /**
     * Generates a passphrase consisting of the number of words.
     * @param wordCount number of words the passphrase contain
     * @param random number using for rolling dice
     * @return passphrase
     */
    public String generatePassphrase(int wordCount, Random random) {
        StringBuilder result = new StringBuilder();
        for (int wordIndex = 0; wordIndex < wordCount; wordIndex++) {
            StringBuilder code = new StringBuilder(DICE_AMOUNT);
            for (int dieIndex = 0; dieIndex < DICE_AMOUNT; dieIndex++) {
                code.append(random.nextInt(DIE_FACES) + 1);
            }
            if (wordIndex > 0) {
                result.append(' ');
            }
            result.append(wordForCode(code.toString()));
        }
        return result.toString();
    }
}
 