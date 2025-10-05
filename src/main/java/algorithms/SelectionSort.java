package algorithms;

public class SelectionSort {

    public static void sort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return; // ничего не делаем
        }

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // ищем индекс минимального элемента
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // меняем местами текущий и минимальный элемент
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
}