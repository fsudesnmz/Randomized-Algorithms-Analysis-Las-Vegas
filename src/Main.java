import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Las Vegas Algoritması Analizi Başladı ===");

        // 1. Veri Hazırlığı
        DataGenerator generator = new DataGenerator();
        int[] dataset = generator.generate();
        double p = generator.calculateSuccessProbability();

        // 2. Algoritma ve İstatistik Hazırlığı
        LasVegasSearcher searcher = new LasVegasSearcher(dataset);
        StatisticsManager stats = new StatisticsManager();
        List<SearchResult> allResults = new ArrayList<>();

        // 3. Deneyi 100 Kez Çalıştır
        for (int i = 0; i < Configuration.ITERATION_COUNT; i++) {
            allResults.add(searcher.search());
        }

        // 4. Analiz
        double avgSteps = stats.calculateAverageSteps(allResults);
        double avgTime = stats.calculateAverageTime(allResults);
        double stdDev = stats.calculateStandardDeviation(allResults, avgSteps);
        double theoreticalEx = stats.calculateTheoreticalEx(p);

        // 5. Raporlama
        System.out.println("\n--- Teorik Analiz ---");
        System.out.println("Başarı Olasılığı (p): " + p);
        System.out.println("Teorik Beklenen Adım Sayısı E[X] (1/p): " + theoreticalEx);

        System.out.println("\n--- Deneysel Sonuçlar (100 Iterasyon) ---");
        System.out.println("Ortalama Bulunan Adım Sayısı: " + avgSteps);
        System.out.println("Ortalama Çalışma Süresi (ms): " + avgTime);
        System.out.println("Adım Sayısı Standart Sapması: " + stdDev);

        System.out.println("\n--- Karşılaştırma ---");
        System.out.println("Hata Payı (E[X] - Deneysel): " + Math.abs(theoreticalEx - avgSteps));
        System.out.println("=============================================");
    }
}