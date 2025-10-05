Selection Sort Benchmark and Analysis

Overview

This project is about implementing and testing the Selection Sort algorithm in Java.
It includes the main algorithm, unit tests, a performance tracker, and a benchmark runner to measure how the algorithm performs on different input sizes.
The goal is to show how the theoretical time complexity of Selection Sort matches real performance data.

Project Structure

src/
├── main/java/
│   ├── algorithms/
│   │   └── SelectionSort.java
│   ├── metrics/
│   │   └── PerformanceTracker.java
│   └── cli/
│       └── BenchmarkRunner.java
├── test/java/
│   └── algorithms/
│       └── SelectionSortTest.java
docs/
├── analysis-report.pdf
└── performance-plots/
└── selectionsort_performance.png
pom.xml
README.md


Algorithm Description

Selection Sort goes through the array, finds the smallest element, and moves it to the beginning.
Then it repeats the same steps for the rest of the array until everything is sorted.

Time Complexity:
• Best Case: O(n²)
• Average Case: O(n²)
• Worst Case: O(n²)

Space Complexity: O(1)

It’s simple and easy to understand but not efficient for large arrays.

Testing

All tests are written with JUnit 5.
They check that the algorithm works correctly for different cases:
• Empty array
• Single element
• Sorted and reverse-sorted arrays
• Arrays with duplicates
• Random arrays (compared with Java’s Arrays.sort())

File: src/test/java/algorithms/SelectionSortTest.java


Performance Benchmark

Performance tests were run on arrays of different sizes, from 100 to 10,000 elements.
Results were written to selectionsort_results.csv.

Size Time (ms)
100 0.49
1000 3.31
5000 15.73
10000 36.06

Performance Plot

The plot shows how the running time increases as the input size grows.
It confirms the O(n²) time complexity.


Analysis

The results show that Selection Sort behaves as expected.
When the input size increases, the runtime grows much faster, following a quadratic pattern.
It works fine for small arrays but becomes slow for large ones.
Selection Sort is mostly used for learning and analysis, not for real applications.


How to Run
To test:
mvn clean test
To run benchmark:
mvn exec:java -Dexec.mainClass="cli.BenchmarkRunner"

Results will appear in:
• selectionsort_results.csv
• docs/performance-plots/selectionsort_performance.png

Author

Pair 1 – Student B (Tomi)
Implementation, testing, and performance analysis of Selection Sort.