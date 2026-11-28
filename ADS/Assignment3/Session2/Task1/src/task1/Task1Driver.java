
package task1;

public class Task1Driver {

    public static void main(String[] args) {

        System.out.println("=== TASK 1: TOWER OF HANOI (3 DISKS) ===");

        TowerOfHanoi toh = new TowerOfHanoi();

     
        toh.solve(3, 'A', 'C', 'B');

        System.out.println("Total Moves: " + toh.getMoveCount());

        System.out.println("Theoretical Minimum (2^3 - 1): 7");
    }
}
