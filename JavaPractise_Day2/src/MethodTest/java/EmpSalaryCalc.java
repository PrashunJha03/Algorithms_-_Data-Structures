package MethodTest.java;
import java.util.*;
public class EmpSalaryCalc {
	public static double calculateSalary(double sal) {
		double totalsal;
		if (sal >= 50000)
			totalsal =sal +( sal * 0.2);
		else
			totalsal = sal + (sal *0.1);
		return totalsal;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the salary");
		double sal = sc.nextDouble();
		System.out.println(calculateSalary(sal));
	}

}
