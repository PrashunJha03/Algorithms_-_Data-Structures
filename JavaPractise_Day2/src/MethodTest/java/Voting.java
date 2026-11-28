package MethodTest.java;
import java.util.*;
public class Voting {

	static boolean iseligible(int age) {
		if(age>=18) {
			return true;
		}
		return false;
	}
	
	public static void main(String[] args) {
		Scanner s  = new Scanner(System.in);
		System.out.println("Enter the Age : ");
		int age = s.nextInt();
		System.out.println(iseligible(age));
		
		s.close();
	}

}
