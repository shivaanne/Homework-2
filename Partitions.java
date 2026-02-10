// Partitions.java
import java.util.Arrays;

public class Partitions {

    /**
     * Lomuto partition scheme
     *
     * We choose the last element as the pivot.
     * Everything smaller than or equal to the pivot goes to the left.
     * Everything larger goes to the right.
     *
     * The method returns the index where the pivot finally ends up.
     */
    public static int lomutoPartition(int[] arr, int low, int high) {

        // Basic safety checks
        if (arr == null) throw new IllegalArgumentException("Array is null");
        if (arr.length == 0) return -1;

        int pivot = arr[high];     // Pick the last element as the pivot
        int i = low - 1;           // i tracks where the "small elements" end

        // Go through the array from low to just before the pivot
        for (int j = low; j < high; j++) {

            // If current element belongs on the left side
            if (arr[j] <= pivot) {
                i++;               // move boundary of smaller elements
                swap(arr, i, j);   // put current element in the correct spot
            }
        }

        // Put pivot right after the last smaller element
        swap(arr, i + 1, high);

        // Return the pivot's final position
        return i + 1;
    }

    /**
     * Hoare partition scheme
     *
     * We choose the middle element as the pivot.
     * Two pointers move toward each other:
     *  - left pointer moves right until it finds something too big
     *  - right pointer moves left until it finds something too small
     *
     * When pointers cross, we stop.
     * The pivot does NOT necessarily land at the returned index.
     */
    public static int hoarePartition(int[] arr, int low, int high) {

        // Safety checks
        if (arr == null) throw new IllegalArgumentException("Array is null");
        if (arr.length == 0) return -1;

        int pivot = arr[(low + high) / 2]; // Choose middle element
        int i = low - 1;                   // Left pointer
        int j = high + 1;                  // Right pointer

        while (true) {

            // Move i right until element is >= pivot
            do {
                i++;
            } while (arr[i] < pivot);

            // Move j left until element is <= pivot
            do {
                j--;
            } while (arr[j] > pivot);

            // If pointers cross, partitioning is done
            if (i >= j) {
                return j;
            }

            // Otherwise, swap the misplaced elements
            swap(arr, i, j);
        }
    }

    // Simple helper method to swap two elements
    private static void swap(int[] arr, int i, int j) {
        if (i == j) return;
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Helper method for tests to avoid modifying original arrays
    public static int[] copy(int[] arr) {
        return arr == null ? null : Arrays.copyOf(arr, arr.length);
    }
}
