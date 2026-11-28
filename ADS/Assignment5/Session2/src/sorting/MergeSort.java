package sorting;

public class MergeSort {
	 /**
     * Public entry method for Merge Sort.
     * Allocates auxiliary array only once.
     */
    public static void sort(int[] arr) {

        if (arr == null || arr.length <= 1) {
            return;
        }

        int[] aux = new int[arr.length];

        sort(arr, aux, 0, arr.length - 1);
    }

    /**
     * Recursive helper method.
     */
    private static void sort(int[] arr, int[] aux,
                             int low, int high) {

        // Base case
        if (low >= high) {
            return;
        }

        // Find middle index safely
        int mid = low + (high - low) / 2;

        // Sort left half
        sort(arr, aux, low, mid);

        // Sort right half
        sort(arr, aux, mid + 1, high);

        // Merge both sorted halves
        merge(arr, aux, low, mid, high);
    }

    /**
     * Merge two sorted subarrays.
     */
    private static void merge(int[] arr, int[] aux,
                              int low, int mid, int high) {

        // Copy elements into auxiliary array
        for (int k = low; k <= high; k++) {
            aux[k] = arr[k];
        }

        int i = low;
        int j = mid + 1;

        // Merge the two sorted halves
        for (int k = low; k <= high; k++) {

            if (i > mid) {

                arr[k] = aux[j++];

            }
            else if (j > high) {

                arr[k] = aux[i++];

            }
            else if (aux[i] <= aux[j]) {

                // <= preserves stability
                arr[k] = aux[i++];

            }
            else {

                arr[k] = aux[j++];

            }
        }
    }
}
