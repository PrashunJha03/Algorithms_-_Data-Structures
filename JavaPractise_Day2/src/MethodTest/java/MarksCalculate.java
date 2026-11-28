package MethodTest.java;
import java.util.*;

public class MarksCalculate {
	public static void grade() 
	{
		Scanner scanner = new Scanner(System.in);
		 System.out.print("Enter an marks: ");
		 int marks = scanner.nextInt();
		 if(marks>=90)
		 {
			 System.out.print("Grade A ");
		 }
		 else if(marks>=70)
		 {
			 System.out.print("Grade B ");
		 }
		 else if(marks>=60)
		 {
			 System.out.print("Grade c ");
		 }
		 else if(marks>=50)
		 {
			 System.out.print("Grade D ");
		 }
		 else
		 {
			 System.out.print("Fail");
		 }
		
	}

	public static void main(String[] args) {
		grade();
		
	}

}
