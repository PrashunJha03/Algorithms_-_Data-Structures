package co.search;

public class BinarySearch {

	public static void main(String[] args) {
		
		int[] arr  = {10, 80, 90, 100, 201, 209};
		
		int target = 201;
		
		int low = 0;
		int high = arr.length - 1;
		boolean found = false;
		while (low <= high)
		{
			int mid = (low + high) / 2;
			
			if(arr[mid] == target)
			{
				System.out.println("Element found at index : "+mid);
				found = true;
				break;
			}
			else if(arr[mid] < target)
			{
				low = mid + 1;
			}
			else
			{
				high = mid - 1;
			}
		}
		if (!found)
		{
			System.out.println("Element not Found !!");
		}
	}

}
