
package task2;

public class CircularLinkedList {

   
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head = null;
    private Node tail = null;

    public void add(int data) {

        Node newNode = new Node(data);

      
        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

   
    public boolean delete(int data) {

        
        if (head == null) {
            return false;
        }

        Node current = head;
        Node previous = tail;

       
        do {
            if (current.data == data) {

                
                if (head == tail) {
                    head = null;
                    tail = null;
                }

             
                else if (current == head) {
                    head = head.next;
                    tail.next = head;
                }

               
                else if (current == tail) {
                    previous.next = head;
                    tail = previous;
                }

                else {
                    previous.next = current.next;
                }

                return true;
            }

            previous = current;
            current = current.next;

        } while (current != head);

     
        return false;
    }

    public void display() {

        if (head == null) {
            System.out.println("Circular List: (empty)");
            return;
        }

        System.out.print("Circular List: ");

        Node current = head;

        do {
            System.out.print(current.data + " -> ");
            current = current.next;

        } while (current != head);

        System.out.println("(head: " + head.data + ")");
    }
}
