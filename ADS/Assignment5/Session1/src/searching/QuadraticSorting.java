package searching;

public class QuadraticSorting {
	/**
     * Selection Sort
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public static void selectionSort(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            // Assume current position has minimum
            int minIdx = i;

            // Find minimum in unsorted portion
            for (int j = i + 1; j < n; j++) {

                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }

            // Perform one swap per pass
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }

    /**
     * Insertion Sort
     * Best Case: O(n)
     * Average/Worst Case: O(n^2)
     * Space Complexity: O(1)
     */
    public static void insertionSort(int[] arr) {

        int n = arr.length;

        for (int i = 1; i < n; i++) {

            int key = arr[i];
            int j = i - 1;

            // Shift larger elements to the right
            while (j >= 0 && arr[j] > key) {

                arr[j + 1] = arr[j];
                j--;
            }

            // Insert key at correct position
            arr[j + 1] = key;
        }
    }
}
