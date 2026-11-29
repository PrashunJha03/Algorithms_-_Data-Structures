package co.sorting;

import java.util.Scanner;

public class BinarySearch {
	private static int passes;
	private static int binarySearch(int[] data, int searchNum) {
		passes = 0;
		int minIndex = 0;
		int maxIndex = data.length - 1;
		
		while (minIndex <= maxIndex) {
			passes++;
			int midIndex = (minIndex + maxIndex) / 2;
			if (searchNum == data[midIndex]) {
				return midIndex;
			}
			
			if (searchNum > data[midIndex]) {
				minIndex = midIndex + 1;
			} 
			
			else {
				maxIndex = midIndex - 1;
			}
		}
		
		return -1;
	}

	public static void main(String[] args) {
		int[] data = new int [1_000_000_000];
		for(int i=0; i<data.length; i++) {
			data[i] = i;
		}

		int num = readInt("Enter a number to search: ");
		int index = binarySearch(data, num);

		if (index == -1) {
			printf("%d not found in the array!\n", num);
		} else {
			printf("%d found in the array at index %d\n", num, index);
		}
		printf("passes = %d\n", passes);

	}

	public static void printf(String msg, Object...args) {
		System.out.printf(msg, args);
	}

	@SuppressWarnings("unused")
	private static void print(String msg) {
		System.out.println(msg);
		
	}

	@SuppressWarnings("resource")
	public static int readInt(String msg) {
		System.out.print(msg);
		Scanner sc = new Scanner(System.in);
		return sc.nextInt();
	}



	
}
