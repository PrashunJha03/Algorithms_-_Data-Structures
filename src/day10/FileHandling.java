package day10;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandling {

	public static void main(String[] args) throws IOException 
	{

		FileWriter fw = new FileWriter("Java.txt");
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter Your Words ");
		String Str = sc.nextLine();
		
		
		//fw.write(Str);
		
//		fw.close();
//		System.out.println("File Write Over !!");
		
//		FileReader fr = new FileReader ("Java.txt");
//		char ch = (char) fr.read();
//		
//		System.out.println(ch);
		
		while( !(Str = sc.nextLine()).equals("exit"))
		{
			fw.write(Str);
		}
		System.out.println();
}}


