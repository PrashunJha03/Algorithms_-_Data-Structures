package MethodTest.java;
import java.util.*;

public class Reverse {
	static void rev(int a) {
		while(a>0) {
		int  q =a/10;
		int rem = a%10;
		a =q;
		System.out.print(rem);
		}
	
	
	}
	static void sum(int a) {
	 
		int t =0;
		while(a>0) {
		t+= a;
		}
		System.out.println(t);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		rev(a);
		sum(a);
}
}
		