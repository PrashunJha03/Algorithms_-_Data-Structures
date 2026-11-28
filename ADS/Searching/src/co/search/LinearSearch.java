package co.search;

public class LinearSearch {

	public static void main(String[] args) {
		
		int [] arr = { 5, 10, 8, 40, 31};
		
		int target = 40;
		boolean found = false;
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] == target)
			{
				System.out.println("Element Found at Index : "+i);
				found = true;
				break;
			}
		}
		if(!found)
		{
				System.out.println("Element Not Found");	
		}

	}

}
