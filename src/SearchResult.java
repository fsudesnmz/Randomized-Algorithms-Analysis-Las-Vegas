public class SearchResult {
    private final int steps;
    private final double durationMs;

    public SearchResult(int steps, double durationMs) {
        this.steps = steps;
        this.durationMs = durationMs;
    }

    public int getSteps() { return steps; }
    public double getDurationMs() { return durationMs; }
}