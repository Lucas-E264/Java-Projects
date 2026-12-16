public class CaesarCypher {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

    public static String encodeMessage(String input, int rotation) {
        String rotatedAlphabet = rotateAlphabet(rotation);
        StringBuilder encodedMessage = new StringBuilder();

        for (char c : input.toCharArray()) {
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) { // Check if the character is a letter
                char lowerCaseChar = Character.toLowerCase(c); // Convert to lowercase for consistency
                int index = ALPHABET.indexOf(lowerCaseChar);
                char encodedChar = (index != -1) ? rotatedAlphabet.charAt(index) : c;
                if (Character.isUpperCase(c)) {
                    encodedMessage.append(Character.toUpperCase(encodedChar)); // Maintain original case
                } else {
                    encodedMessage.append(encodedChar);
                }
            } else {
                encodedMessage.append(c); // Pass non-letter characters unchanged
            }
        }

        return encodedMessage.toString();
    }

    public static String decodeMessage(String encodedMessage, String targetWord) {
        int rotationFound = -1; // Initialize rotationFound to indicate not found
        String decodedMessage = "";

        for (int rotation = 1; rotation <= 25; rotation++) {
            String rotatedAlphabet = rotateAlphabet(rotation);
            StringBuilder decodedBuilder = new StringBuilder();

            for (char c : encodedMessage.toCharArray()) {
                if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) { // Check if the character is a letter
                    char lowerCaseChar = Character.toLowerCase(c); // Convert to lowercase for consistency
                    int index = rotatedAlphabet.indexOf(lowerCaseChar);
                    char decodedChar = (index != -1) ? ALPHABET.charAt(index) : c;
                    if (Character.isUpperCase(c)) {
                        decodedBuilder.append(Character.toUpperCase(decodedChar)); // Maintain original case
                    } else {
                        decodedBuilder.append(decodedChar);
                    }
                } else {
                    decodedBuilder.append(c); // Pass non-letter characters unchanged
                }
            }

            if (decodedBuilder.toString().contains(targetWord)) {
                rotationFound = rotation;
                decodedMessage = decodedBuilder.toString();
                break;
            }
        }

        if (rotationFound != -1) {
            return "Rotation needed to decode: " + rotationFound + "\nDecoded message: " + decodedMessage;
        } else {
            return "Unable to decode the message with the provided word.";
        }
    }

    private static String rotateAlphabet(int rotation) {
        rotation = rotation % 26; // Ensure rotation stays within 0-25
        String rotatedAlphabet = ALPHABET.substring(rotation) + ALPHABET.substring(0, rotation);
        return rotatedAlphabet;
    }
}