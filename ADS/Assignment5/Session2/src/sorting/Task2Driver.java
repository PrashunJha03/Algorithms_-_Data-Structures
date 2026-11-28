package sorting;

import java.util.Arrays;

public class Task2Driver {
	public static void main(String[] args) {

        System.out.println("=== TASK 2: QUICK SORT ===");

        int[] arr2 = {35, 10, 80, 45, 90, 20, 50};

        System.out.println("Original Array: "
                + Arrays.toString(arr2));

        QuickSort.sort(arr2);

        System.out.println("Quick Sorted: "
                + Arrays.toString(arr2));
    }
}
