import java.util.List;

public class StatisticsManager {

    public double calculateAverageSteps(List<SearchResult> results) {
        return results.stream().mapToInt(SearchResult::getSteps).average().orElse(0.0);
    }

    public double calculateAverageTime(List<SearchResult> results) {
        return results.stream().mapToDouble(SearchResult::getDurationMs).average().orElse(0.0);
    }

    public double calculateStandardDeviation(List<SearchResult> results, double mean) {
        double sum = 0;
        for (SearchResult res : results) {
            sum += Math.pow(res.getSteps() - mean, 2);
        }
        return Math.sqrt(sum / results.size());
    }

    // Matematiksel Beklenen Değer Hesabı: E[X] = 1/p
    public double calculateTheoreticalEx(double p) {
        if (p == 0) return 0;
        return 1.0 / p;
    }
}