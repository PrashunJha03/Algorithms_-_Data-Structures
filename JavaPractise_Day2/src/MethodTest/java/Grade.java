package MethodTest.java;
import java.util.*;

public class Grade {
	public static void calculateGrade(int g) {
		if (g>=90 && g<=100) {
			System.out.println("Passed with Grade A");
		}
		else if (g>=75 && g<=89) {
			System.out.println("Passed with Grade B");
		}
		else if (g>=60 && g<=74) {
			System.out.println("Passed with Grade C");
		}
		else if (g>=50 && g<=59) {
			System.out.println("Passed with Grade D");
		}
		else {
			System.out.println("FAILED Grade F");
		}
		return;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Percentage : ");
		int per = sc.nextInt();
		calculateGrade(per);	
		}

}
