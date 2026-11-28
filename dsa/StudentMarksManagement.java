package dsa;

import java.util.Scanner;

public class StudentMarksManagement {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        
	        System.out.print("Enter number of students: ");
	        int n = sc.nextInt();

	      
	        int[] marks = new int[n];

	       
	        System.out.println("Enter marks:");
	        for (int i = 0; i < n; i++) {
	            System.out.print("Student " + (i + 1) + ": ");
	            marks[i] = sc.nextInt();
	        }

	        System.out.println("----------------------------------------");

	       
	        System.out.println("All Student Marks:");
	        for (int i = 0; i < n; i++) {
	            System.out.print(marks[i] + " ");
	        }
	        System.out.println();

	        
	        int highest = marks[0];

	        for (int i = 1; i < n; i++) {
	            if (marks[i] > highest) {
	                highest = marks[i];
	            }
	        }

	        System.out.println("Highest Mark: " + highest);

	       
	        System.out.print("Enter mark to search: ");
	        int searchMark = sc.nextInt();

	        boolean found = false;

	        for (int i = 0; i < n; i++) {
	            if (marks[i] == searchMark) {
	                System.out.println("Mark found at position: " + (i + 1));
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            System.out.println("Mark not found.");
	        }

	        
	        int countAbove75 = 0;

	        for (int i = 0; i < n; i++) {
	            if (marks[i] > 75) {
	                countAbove75++;
	            }
	        }

	        System.out.println(
	            "Number of students scoring above 75: " + countAbove75
	        );

	        System.out.println("----------------------------------------");

	        sc.close();
	    }
	}
