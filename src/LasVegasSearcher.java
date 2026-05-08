import java.util.Random;

public class LasVegasSearcher {
    private final int[] data;
    private final Random random;

    public LasVegasSearcher(int[] data) {
        this.data = data;
        // Algoritmanın her seferinde farklı rastgelelik sunması için 
        // studentId'ye bağlı ama dinamik bir seed.
        this.random = new Random();
    }

    public SearchResult search() {
        long startTime = System.nanoTime();
        int steps = 0;

        // Las Vegas: Doğru sonucu bulana kadar durma!
        while (true) {
            steps++;
            int randomIndex = random.nextInt(data.length);

            if (Configuration.isTarget(data[randomIndex])) {
                long endTime = System.nanoTime();
                double duration = (endTime - startTime) / 1_000_000.0; // ns to ms
                return new SearchResult(steps, duration);
            }
        }
    }
}