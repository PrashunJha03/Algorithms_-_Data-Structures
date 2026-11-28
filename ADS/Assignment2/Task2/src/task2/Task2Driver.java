
package task2;

public class Task2Driver {

    public static void main(String[] args) {

        System.out.println("=== TASK 2: SINGLY LINKED LIST VERIFICATION ===");

        StudentWaitingList list = new StudentWaitingList();

     
        list.addLast(102, "Bob");
        list.addLast(103, "Charlie");

     
        list.addFirst(101, "Alice");

        list.display();

        System.out.println("List Size: " + list.size());


        boolean removed102 = list.removeByRollNo(102);

        System.out.println("Removed Roll 102 (Bob): " + removed102);

        list.display();


        boolean removed999 = list.removeByRollNo(999);

        System.out.println("Removed Roll 999: " + removed999);

        list.display();

        System.out.println("Final List Size: " + list.size());
    }
}
