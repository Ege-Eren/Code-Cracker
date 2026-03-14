import java.util.Random;

public class CodeGenerator {
    private static final char[] POOL = {'A','B','C','D','E','F'};
    private final Random rand = new Random();

    public String generateCode() {
        StringBuilder sb = new StringBuilder(4);
        for (int i = 0; i < 4; i++) {
            sb.append(POOL[rand.nextInt(POOL.length)]);
        }
        return sb.toString();
    }
}
