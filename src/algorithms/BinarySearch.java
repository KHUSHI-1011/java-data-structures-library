package algorithms;

/**
 * Binary search on a sorted array. Returns index of key, or -1 if not found.
 */
public class BinarySearch {

    /** Array must be sorted in ascending order. */
    public static int search(int[] arr, int key) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key) return mid;
            if (arr[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
