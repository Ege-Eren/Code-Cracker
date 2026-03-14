import java.util.Scanner;

public class PlayerInput {
    private final Scanner scanner;
    private static final int CODE_LENGTH = 4;

    public PlayerInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readGuess() {
        while (true) {
            System.out.print("Enter your guess (4 letters A-F): ");
            String line = scanner.nextLine().trim().toUpperCase();
            if (line.length() != CODE_LENGTH) {
                System.out.println("Incorrect length. Enter 4 characters.");
                continue;
            }
            if (!line.matches("[A-F]{4}")) {
                System.out.println("Invalid character. Use only the letters A-F.");
                continue;
            }
            return line;
        }
    }
}
