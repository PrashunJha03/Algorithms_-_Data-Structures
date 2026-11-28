package co.hash;

public class hash {
	
	public static void main(String[] args)
	{
		int[] hashTable = new int[10];
		
		for(int i=0; i<10; i++)
		{
			hashTable[i] = -1;
		}
		
		int[] numbers =  {12, 25, 33, 42};
		
		//below the important function
	
		for(int num: numbers)
		{
			int index = num % 10;
			
			while(hashTable[index] !=  -1)
			{
				index = (index+1) % 10;
				
			}
			hashTable[index] = num;
		}
		
		System.out.println("Hashtable :");
		for( int i=0; i<10; i++)
		{
			System.out.println(i + " ->" + hashTable[i]);
		}
		
		//search element
		int key= 64;
		int index =  key %10;
		
		while(hashTable[index] != -1)
		{
			if(hashTable[index] == key)
			{
				System.out.println("Element found at index :" + index );
				return;
			}
			index  = (index + 1) % 10;
			
		}
		System.out.println("Element not found !!");
				
		
	}
}
