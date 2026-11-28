// 1.	Write a C# program to calculate "area of circle" based on the given "radius" value. Note radius is 3.14
using System;

class AreaofCircle
{
    static void Main()
    {
        Console.Write("Enter a radius :");
        int radius =  Convert.ToInt32(Console.ReadLine());
        int area =Convert.ToInt32( radius * radius * 3.14);
         Console.Write("Area of circle :" + area );
    }
}
