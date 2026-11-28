
package task1;

public class TowerOfHanoi {

    private int moveCount = 0;

    public void solve(int n, char source, char target, char auxiliary) {

  
        if (n == 1) {
            moveCount++;

            System.out.println(
                "Step " + moveCount +
                ": Move disk 1 from Rod " + source +
                " -> Rod " + target
            );

            return;
        }

      
        solve(n - 1, source, auxiliary, target);

   
        moveCount++;

        System.out.println(
            "Step " + moveCount +
            ": Move disk " + n +
            " from Rod " + source +
            " -> Rod " + target
        );

   
        solve(n - 1, auxiliary, target, source);
    }

   
    public int getMoveCount() {
        return moveCount;
    }
}
