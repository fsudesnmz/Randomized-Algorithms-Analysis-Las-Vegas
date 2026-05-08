import java.util.Random;

public class DataGenerator {
    private int[] data;

    public DataGenerator() {
        this.data = new int[Configuration.DATA_SIZE];
    }

    public int[] generate() {
        // Seed zorunluluğu: Öğrenci numarası ile besleniyor
        Random rand = new Random(Configuration.STUDENT_ID);
        for (int i = 0; i < Configuration.DATA_SIZE; i++) {
            data[i] = rand.nextInt(1000000); // 0 - 1M arası sayılar
        }
        return data;
    }

    // Teorik olasılığı (p) hesaplamak için hedef eleman sayısını bulur
    public double calculateSuccessProbability() {
        int targetCount = 0;
        for (int x : data) {
            if (Configuration.isTarget(x)) {
                targetCount++;
            }
        }
        return (double) targetCount / Configuration.DATA_SIZE;
    }
}