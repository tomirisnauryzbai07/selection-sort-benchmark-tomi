package cli;

import algorithms.SelectionSort;
import metrics.PerfomanceTracker;

import java.util.Random;

public class BenchmarkRunner {

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000, 10000};

        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            long time = PerfomanceTracker.measureExecutionTime(() -> SelectionSort.sort(arr));
            PerfomanceTracker.printBenchmark("SelectionSort", size, time);
            PerfomanceTracker.saveToCSV("SelectionSort", size, time, "selectionsort_results.csv");
        }
    }

    private static int[] generateRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(10_000);
        }
        return arr;
    }
}
