package MethodTest.java;
import java.util.*;

public class ElectricBill {
	public static double calculateAmt(int u)
	{
		double amt;
		if(u>=0 && u<=100)
		{
			System.out.println("Bill = "+ (amt=2*u));
		}
		else if(u>=101 && u<=200)
		{
			System.out.println("Bill = "+ (amt=3*u));
		}
		else if(u>=201 && u<=300)
		{
			System.out.println("Bill = "+ (amt=5*u));
		}
		else
		{
			System.out.println("Bill = "+ (amt=7*u));
		}
		return(amt);
	}

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("***********ELERCTICITY BILL***************");
		
		 System.out.println("Enter Units: ");
		 int units = sc.nextInt();
		 calculateAmt(units);

	}

}
