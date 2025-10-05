package metrics;

import java.io.FileWriter;
import java.io.IOException;

public class PerfomanceTracker {

    public static long measureExecutionTime(Runnable algorithm) {
        long start = System.nanoTime();
        algorithm.run();
        long end = System.nanoTime();
        return (end - start);
    }

    public static void printBenchmark(String algorithmName, int size, long timeNs) {
        double timeMs = timeNs / 1_000_000.0;
        System.out.printf("%s | Size: %d | Time: %.3f ms%n", algorithmName, size, timeMs);
    }

    public static void saveToCSV(String algorithmName, int size, long timeNs, String filePath) {
        double timeMs = timeNs / 1_000_000.0;
        try (FileWriter writer = new FileWriter(filePath, true)) {
            writer.write(String.format("%s,%d,%.3f%n", algorithmName, size, timeMs));
        } catch (IOException e) {
            System.err.println("Error writing to CSV: " + e.getMessage());
        }
    }
}
