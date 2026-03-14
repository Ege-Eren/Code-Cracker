import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GameManager {
    private final CodeGenerator generator = new CodeGenerator();
    private final PlayerInput input;
    private final int maxAttempts = 10;

    public GameManager(Scanner scanner) {
        this.input = new PlayerInput(scanner);
    }

    public void play() {
        String secret = generator.generateCode();
        // debug: System.out.println("DEBUG secret: " + secret);
        int attempts = 0;
        while (attempts < maxAttempts) {
            attempts++;
            System.out.println("\nAttempt " + attempts + " / " + maxAttempts);
            String guess = input.readGuess();
            GameResult res = evaluate(secret, guess);
            System.out.println("Exact: " + res.getExact() + " | Partial: " + res.getPartial());
            if (res.getExact() == 4) {
                System.out.println("Congratulations! You guessed the code!: " + secret);
                return;
            }
        }
        System.out.println("Your time is up. Secret code: " + secret);
    }

    private GameResult evaluate(String secret, String guess) {
        int exact = 0;
        Map<Character,Integer> secretFreq = new HashMap<>();
        Map<Character,Integer> guessFreq = new HashMap<>();

        for (int i = 0; i < secret.length(); i++) {
            char s = secret.charAt(i);
            char g = guess.charAt(i);
            if (s == g) exact++;
            else {
                secretFreq.put(s, secretFreq.getOrDefault(s,0)+1);
                guessFreq.put(g, guessFreq.getOrDefault(g,0)+1);
            }
        }
        int partial = 0;
        for (Map.Entry<Character,Integer> e : guessFreq.entrySet()) {
            char c = e.getKey();
            int countInGuess = e.getValue();
            int countInSecret = secretFreq.getOrDefault(c, 0);
            partial += Math.min(countInGuess, countInSecret);
        }
        return new GameResult(exact, partial);
    }
}

