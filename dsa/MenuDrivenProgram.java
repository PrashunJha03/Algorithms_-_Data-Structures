package dsa;

import java.util.Scanner;

public class MenuDrivenProgram {

	public static void main(String[] args) {
		    
		Scanner sc = new Scanner(System.in);

		       
		        System.out.print("Enter size of Array: ");
		        int size = sc.nextInt();

		        int[] arr = new int[size];
		        int count = 0;

		        while (true) {
		            System.out.println("\n**************************************************");
		            System.out.println("Menu:");
		            System.out.println("1. Insert");
		            System.out.println("2. Delete");
		            System.out.println("3. Search");
		            System.out.println("4. Display");
		            System.out.println("5. Exit");
		            System.out.println("**************************************************");

		            System.out.print("Enter your choice: ");
		            int choice = sc.nextInt();

		            switch (choice) {

		                case 1:
		                    
		                    if (count == size) {
		                        System.out.println("Array is full. Cannot insert.");
		                    } else {
		                        System.out.print("Enter element: ");
		                        int element = sc.nextInt();

		                        System.out.print("Enter position (1 to " + (count + 1) + "): ");
		                        int pos = sc.nextInt();

		                        if (pos < 1 || pos > count + 1) {
		                            System.out.println("Invalid position.");
		                        } else {
		                           
		                            for (int i = count; i >= pos; i--) {
		                                arr[i] = arr[i - 1];
		                            }

		                            arr[pos - 1] = element;
		                            count++;

		                            System.out.println("Element inserted successfully.");
		                        }
		                    }
		                    break;

		                case 2:
		                   
		                    if (count == 0) {
		                        System.out.println("Array is empty. Cannot delete.");
		                    } else {
		                        System.out.print("Enter position to delete (1 to " + count + "): ");
		                        int pos = sc.nextInt();

		                        if (pos < 1 || pos > count) {
		                            System.out.println("Invalid position.");
		                        } else {
		                            
		                            for (int i = pos - 1; i < count - 1; i++) {
		                                arr[i] = arr[i + 1];
		                            }

		                            count--;

		                            System.out.println("Element deleted successfully.");
		                        }
		                    }
		                    break;

		                case 3:
		                   
		                    if (count == 0) {
		                        System.out.println("Array is empty.");
		                    } else {
		                        System.out.print("Enter element to search: ");
		                        int element = sc.nextInt();

		                        boolean found = false;

		                        for (int i = 0; i < count; i++) {
		                            if (arr[i] == element) {
		                                System.out.println(
		                                    "Element found at position: " + (i + 1)
		                                );
		                                found = true;
		                                break;
		                            }
		                        }

		                        if (!found) {
		                            System.out.println("Element not found.");
		                        }
		                    }
		                    break;

		                case 4:
		                
		                    if (count == 0) {
		                        System.out.println("Array is empty.");
		                    } else {
		                        System.out.println("Array elements:");

		                        for (int i = 0; i < count; i++) {
		                            System.out.print(arr[i] + " ");
		                        }

		                        System.out.println();
		                    }
		                    break;

		                case 5:
		                 
		                    System.out.println("Program Closedassaasasdasaasaasaasaasaassaassasaasaasaasaasaasaasasasasa.");
		                    sc.close();
		                    return;

		                default:
		                    System.out.println("Invalid choice. Please enter 1 to 5.");
		            }
		        }
		    }
		}

