package co.sorting;

import java.util.Scanner;



public class SequentialSearch {
	
	private static int sequentialSearch(int[] data, int num)
	{
		for (int i = 0; i< data.length; i++ )
		{
			if(data[i] == num)
			{
				return i;
			}
		}
		return -1;
	}
	
	public static void main(String[] args) {

		int[] data = { 19, 49, 58, 22, 129, 59, 39, 23, 109, 444 };

		int num = readInt("Enter a number to search: ");
		int index = sequentialSearch(data, num);
		if (index == -1) {
			printf("%d not found in the array!\n", num);
		} else {
			printf("%d found in the array at index %d\n", num, index);
		}

	}

	public static void print(String msg) {
		System.out.println(msg);
	}
	
	public static void printf(String msg, Object...args) {
		System.out.printf(msg, args);
	}	
	@SuppressWarnings("resource")
	public static int readInt(String msg) {
		System.out.print(msg);
		Scanner sc = new Scanner(System.in);
		return sc.nextInt();
	}

	
	

}
