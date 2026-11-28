package dsa;

import java.util.Scanner;

public class StackUsingArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Stack: ");
        int size = sc.nextInt();

        int[] stack = new int[size];

        int top = -1;

        while (true) {
            System.out.println("\n****************************************");
            System.out.println("           STACK MENU");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.println("****************************************");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    
                    if (top == size - 1) {
                        System.out.println("Stack Overflow! Stack is full.");
                    } else {
                        System.out.print("Enter element to push: ");
                        int element = sc.nextInt();

                        top++;
                        stack[top] = element;

                        System.out.println("Element pushed successfully.");
                    }
                    break;

                case 2:
                    
                    if (top == -1) {
                        System.out.println("Stack Underflow! Stack is empty.");
                    } else {
                        System.out.println("Popped element: " + stack[top]);
                        top--;
                    }
                    break;

                case 3:
                    
                    if (top == -1) {
                        System.out.println("Stack is empty. Nothing to peek.");
                    } else {
                        System.out.println("Top element: " + stack[top]);
                    }
                    break;

                case 4:
                   
                    if (top == -1) {
                        System.out.println("Stack is empty.");
                    } else {
                        System.out.println("Stack elements:");

                        for (int i = top; i >= 0; i--) {
                            System.out.println(stack[i]);
                        }
                    }
                    break;

                case 5:
                 
                    System.out.println("Program Closed.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please enter 1 to 5.");
            }
        }
    }
}

