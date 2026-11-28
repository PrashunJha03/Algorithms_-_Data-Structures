package MethodTest.java;
import java.util.*;


public class DiscountCalculation {
	
	public static double calculateFinalPrice(double p) {
		double discount;
		double finalPrice;
		double discountamt = 0;
	
		if(p>=10000)
		{
			discountamt=p * 20/100;
		}
		else if(p>= 5000 && p<=9999)
		{
			discountamt=p * 10/100;
		}
		else if(p>= 2000 && p<=4999)
		{
			discountamt=p * 5/100;
		}
		else if(p<2000)
		{
			System.out.println("Not able");
		}

		finalPrice = p - discountamt;
		return finalPrice;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the price :");
		double price =  sc.nextDouble();
		System.out.println("Enter the Product ID :");
		int prodid =  sc.nextInt();
		System.out.println("Enter the Product name:");
		String productname =  sc.next();
		double finalPrice = calculateFinalPrice(price);
		System.out.println(finalPrice);

	}

}
