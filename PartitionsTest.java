// PartitionsTest.java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PartitionsTest {

    // Arrays provided in the assignment
    private static final int[] SORTED = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
    private static final int[] EMPTY = {};
    private static final int[] UNSORTED = {84, 3, 7, 1, 9, 6, 2, 5};



    @Test
    void lomuto_sortedArray() {
        int[] arr = Partitions.copy(SORTED);

        int pivotIndex = Partitions.lomutoPartition(arr, 0, arr.length - 1);
        int pivotValue = arr[pivotIndex];

        // Check that everything on the left is <= pivot
        for (int i = 0; i < pivotIndex; i++) {
            assertTrue(arr[i] <= pivotValue);
        }

        // Check that everything on the right is > pivot
        for (int i = pivotIndex + 1; i < arr.length; i++) {
            assertTrue(arr[i] > pivotValue);
        }
    }

    @Test
    void lomuto_emptyArray() {
        int[] arr = Partitions.copy(EMPTY);

        // Empty array should just return -1
        int result = Partitions.lomutoPartition(arr, 0, 0);
        assertEquals(-1, result);
    }

    @Test
    void lomuto_unsortedArray() {
        int[] arr = Partitions.copy(UNSORTED);

        int pivotIndex = Partitions.lomutoPartition(arr, 0, arr.length - 1);
        int pivotValue = arr[pivotIndex];

        for (int i = 0; i < pivotIndex; i++) {
            assertTrue(arr[i] <= pivotValue);
        }

        for (int i = pivotIndex + 1; i < arr.length; i++) {
            assertTrue(arr[i] > pivotValue);
        }
    }


    @Test
    void hoare_sortedArray() {
        int[] arr = Partitions.copy(SORTED);

        int splitIndex = Partitions.hoarePartition(arr, 0, arr.length - 1);
        int pivot = arr[arr.length / 2];

        // Left side should be <= pivot
        for (int i = 0; i <= splitIndex; i++) {
            assertTrue(arr[i] <= pivot);
        }

        // Right side should be >= pivot
        for (int i = splitIndex + 1; i < arr.length; i++) {
            assertTrue(arr[i] >= pivot);
        }
    }

    @Test
    void hoare_emptyArray() {
        int[] arr = Partitions.copy(EMPTY);

        int result = Partitions.hoarePartition(arr, 0, 0);
        assertEquals(-1, result);
    }

    @Test
    void hoare_unsortedArray() {
        int[] arr = Partitions.copy(UNSORTED);

        int splitIndex = Partitions.hoarePartition(arr, 0, arr.length - 1);
        int pivot = arr[arr.length / 2];

        for (int i = 0; i <= splitIndex; i++) {
            assertTrue(arr[i] <= pivot);
        }

        for (int i = splitIndex + 1; i < arr.length; i++) {
            assertTrue(arr[i] >= pivot);
        }
    }
}
