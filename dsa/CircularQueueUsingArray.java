package dsa;

import java.util.Scanner;

public class CircularQueueUsingArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Circular Queue: ");
        int size = sc.nextInt();

        int[] queue = new int[size];

        int front = -1;
        int rear = -1;

        while (true) {
            System.out.println("\n****************************************");
            System.out.println("       CIRCULAR QUEUE MENU");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.println("******************************************");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                   
                    if ((rear + 1) % size == front) {
                        System.out.println("Queue Overflow! Circular Queue is full.");
                    } else {
                        System.out.print("Enter element to enqueue: ");
                        int element = sc.nextInt();

                        if (front == -1) {
                            
                            front = 0;
                            rear = 0;
                        } else {
                           
                            rear = (rear + 1) % size;
                        }

                        queue[rear] = element;

                        System.out.println("Element inserted successfully.");
                    }
                    break;

                case 2:
                   
                    if (front == -1) {
                        System.out.println("Queue Underflow! Circular Queue is empty.");
                    } else {
                        System.out.println("Dequeued element: " + queue[front]);

                        if (front == rear) {
                            
                            front = -1;
                            rear = -1;
                        } else {
                            
                            front = (front + 1) % size;
                        }
                    }
                    break;

                case 3:
                   
                    if (front == -1) {
                        System.out.println("Queue is empty. Nothing to peek.");
                    } else {
                        System.out.println("Front element: " + queue[front]);
                    }
                    break;

                case 4:
                 
                    if (front == -1) {
                        System.out.println("Queue is empty.");
                    } else {
                        System.out.println("Circular Queue elements:");

                        int i = front;

                        while (true) {
                            System.out.print(queue[i] + " ");

                            if (i == rear) {
                                break;
                            }

                            i = (i + 1) % size;
                        }

                        System.out.println();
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

