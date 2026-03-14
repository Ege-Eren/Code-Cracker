public class GameResult {
    private final int exact;
    private final int partial;

    public GameResult(int exact, int partial) {
        this.exact = exact;
        this.partial = partial;
    }

    public int getExact() { return exact; }
    public int getPartial() { return partial; }
}
