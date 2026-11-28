//2.	Write a program to find out "category of height" based on the given height of a person (in inches), using "if".

using System;

class Height
{

    public  void height()
    {
        Console.Write("Enter your height in inches: ");
        double height = Convert.ToDouble(Console.ReadLine());

        if (height < 60)
        {
            Console.WriteLine("Short Height");
        }
        else if (height < 72)
        {
            Console.WriteLine("Average Height");
        }
        else
        {
            Console.WriteLine("Tall Height");

        }
    }
}
 
