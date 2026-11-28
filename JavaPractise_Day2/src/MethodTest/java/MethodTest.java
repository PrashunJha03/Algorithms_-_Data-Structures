package MethodTest.java;
import java.util.*;

public class MethodTest {
	
	public  static void evenOdd()
	{
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter an integer: ");
		int input = scanner.nextInt();
		
		if(input%2==0)
		{
			System.out.println("Even Number");
		}
		else
		{
			System.out.println("number id ODd");
		}
		
	}

	public static void main(String[] args) {
		evenOdd();
		}
	}
