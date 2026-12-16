import java.util.Scanner;

public class CaesarCypherTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String command;

        do {
            System.out.println("Enter 'e' to encode, 'd' to decode, or 'q' to quit:");
            command = scanner.nextLine().trim();

            switch (command) {
                case "e":
                    testEncode(scanner);
                    break;
                case "d":
                    testDecode(scanner);
                    break;
                case "q":
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
                    break;
            }
        } while (!command.equals("q"));

        scanner.close();
    }

    private static void testEncode(Scanner scanner) {
        System.out.println("Enter the string to encode:");
        String input = scanner.nextLine();
        System.out.println("Enter the rotation (1-25):");
        int rotation = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        if (rotation < 1 || rotation > 25) {
            System.out.println("Invalid rotation. Rotation must be between 1 and 25.");
            return;
        }

        String encodedMessage = CaesarCypher.encodeMessage(input, rotation);
        System.out.println("Encoded message: " + encodedMessage);
    }

    private static void testDecode(Scanner scanner) {
        System.out.println("Enter the string to decode:");
        String encodedMessage = scanner.nextLine();
        System.out.println("Enter a word that appears in the decoded string:");
        String targetWord = scanner.nextLine();

        String result = CaesarCypher.decodeMessage(encodedMessage, targetWord);
        System.out.println(result);
    }
}