
package task2;

public class StudentWaitingList {


    private static class Node {
        int rollNo;
        String name;
        Node next;

        Node(int rollNo, String name) {
            this.rollNo = rollNo;
            this.name = name;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;


    public void addFirst(int rollNo, String name) {
        Node newNode = new Node(rollNo, name);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }

        size++;
    }


    public void addLast(int rollNo, String name) {
        Node newNode = new Node(rollNo, name);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }


    public boolean removeByRollNo(int rollNo) {

        if (head == null) {
            return false;
        }


        if (head.rollNo == rollNo) {
            head = head.next;
            size--;

            if (head == null) {
                tail = null;
            }

            return true;
        }

   
        Node current = head;

        while (current.next != null) {

            if (current.next.rollNo == rollNo) {

                Node nodeToRemove = current.next;

                current.next = nodeToRemove.next;

          
                if (nodeToRemove == tail) {
                    tail = current;
                }

                size--;

                return true;
            }

            current = current.next;
        }

    
        return false;
    }


    public void display() {
        Node current = head;

        while (current != null) {
            System.out.print("[" + current.rollNo +
                             ": " + current.name + "] -> ");

            current = current.next;
        }

        System.out.println("null");
    }

 
    public int size() {
        return size;
    }
}
