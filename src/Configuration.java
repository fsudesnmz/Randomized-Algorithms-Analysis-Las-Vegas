public class Configuration {

    public static final long STUDENT_ID = 1240505073L;

    // VERİ BOYUTU (Y < 5 olduğu için 10^5)
    public static final int DATA_SIZE = 100000;

    // DENEY SAYISI
    public static final int ITERATION_COUNT = 100;

    // KOŞUL: Mod 7'ye göre kalan 3 mü?
    public static boolean isTarget(int value) {
        return value % 7 == 3;
    }
}