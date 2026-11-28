using System;

public class NearestThousands
{
	public void calculateNearestThousands()
	{
		Console.WriteLine("Enter a number :");
		int number = Convert.ToInt32(Console.ReadLine());

		int result  = Convert.ToInt32(Math.Round(number/1000.0) *1000);

        Console.WriteLine("Nearest thousand = " + result);
    }
   
}
