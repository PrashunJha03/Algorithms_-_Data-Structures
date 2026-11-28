
package task1;

public class DoublyLinkedList {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head = null;
    private Node tail = null;

    
    public void addFirst(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

  
    public void addLast(int data) {

        Node newNode = new Node(data);

        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

       public boolean delete(int data) {

        if (head == null) {
            return false;
        }

        Node current = head;

      
        while (current != null && current.data != data) {
            current = current.next;
        }

        
        if (current == null) {
            return false;
        }

        
        if (current.prev != null) {
            current.prev.next = current.next;
        } else {
      
            head = current.next;
        }

      
        if (current.next != null) {
            current.next.prev = current.prev;
        } else {
            
            tail = current.prev;
        }

        return true;
    }

   
    public void displayForward() {

        Node current = head;

        System.out.print("Forward: ");

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" <=> ");
            }

            current = current.next;
        }

        System.out.println();
    }

   
    public void displayBackward() {

        Node current = tail;

        System.out.print("Backward: ");

        while (current != null) {
            System.out.print(current.data);

            if (current.prev != null) {
                System.out.print(" <=> ");
            }

            current = current.prev;
        }

        System.out.println();
    }
}
