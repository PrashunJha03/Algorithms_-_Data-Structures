package searching;

public class SearchingAlgorithms {
	/**
     * Linear Search
     * Time Complexity:
     * Best: O(1)
     * Average/Worst: O(n)
     */
    public static int linearSearch(int[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Binary Search
     * Array must be sorted.
     * Time Complexity:
     * Best: O(1)
     * Average/Worst: O(log n)
     */
    public static int binarySearch(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            // Overflow-safe midpoint calculation
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            else if (arr[mid] < target) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
