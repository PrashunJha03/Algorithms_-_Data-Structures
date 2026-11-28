package sorting;

import java.util.Arrays;

public class Task1Driver {
	public static void main(String[] args) {

        System.out.println("=== TASK 1: MERGE SORT ===");

        int[] arr1 = {38, 27, 43, 3, 9, 82, 10};

        System.out.println("Original Array: "
                + Arrays.toString(arr1));

        MergeSort.sort(arr1);

        System.out.println("Merge Sorted: "
                + Arrays.toString(arr1));
    }
}
