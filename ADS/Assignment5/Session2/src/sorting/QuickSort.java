package sorting;

public class QuickSort {
	 /**
     * Public entry method for Quick Sort.
     */
    public static void sort(int[] arr) {

        if (arr == null || arr.length <= 1) {
            return;
        }

        sort(arr, 0, arr.length - 1);
    }

    /**
     * Recursive Quick Sort helper.
     */
    private static void sort(int[] arr, int low, int high) {

        if (low < high) {

            // Partition array and get pivot position
            int pivotIdx = partition(arr, low, high);

            // Sort left partition
            sort(arr, low, pivotIdx - 1);

            // Sort right partition
            sort(arr, pivotIdx + 1, high);
        }
    }

    /**
     * Lomuto Partition Scheme.
     */
    private static int partition(int[] arr, int low, int high) {

        // Last element is pivot
        int pivot = arr[high];

        // Boundary of smaller elements
        int i = low - 1;

        // Traverse elements before pivot
        for (int j = low; j < high; j++) {

            if (arr[j] <= pivot) {

                i++;

                swap(arr, i, j);
            }
        }

        // Place pivot in correct position
        swap(arr, i + 1, high);

        return i + 1;
    }

    /**
     * Swap two array elements.
     */
    private static void swap(int[] arr, int i, int j) {

        int temp = arr[i];

        arr[i] = arr[j];

        arr[j] = temp;
    }
}
