package MethodTest.java;

public class IncrementTest {

	public static void main(String[] args) {
		int a = 0;
//		int b = a++;
//		System.out.println(b);
//		b= ++a;
//		System.out.println(b);
//		b=a++;
//		System.out.println(b);
		int b = a++ + ++a + a++;
		System.out.println(b);
		

	}

}
