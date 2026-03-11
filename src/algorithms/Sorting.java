package algorithms;

/**
 * Sorting algorithms: bubble sort and quicksort. No use of Arrays.sort or built-in collections.
 */
public class Sorting {

    /** Bubble sort: compare adjacent pairs and swap if wrong order. O(n^2). */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    /** Quicksort: partition around pivot, then sort left and right. */
    public static void quicksort(int[] arr) {
        quicksortRec(arr, 0, arr.length - 1);
    }

    private static void quicksortRec(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quicksortRec(arr, low, pi - 1);
            quicksortRec(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }
}
