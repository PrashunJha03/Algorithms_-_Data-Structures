
package task2;

import java.util.Arrays;

public class FibonacciTracker {

    private int naiveCalls = 0;
    private int memoCalls = 0;
    private int[] memo;



    public int fibNaive(int n) {

      
        naiveCalls++;

     
        if (n <= 1) {
            return n;
        }

      
        return fibNaive(n - 1) + fibNaive(n - 2);
    }



    public int fibMemo(int n) {

       
        memo = new int[n + 1];

        Arrays.fill(memo, -1);

        memoCalls = 0;

        return fibMemoHelper(n);
    }

  
    private int fibMemoHelper(int n) {

     
        memoCalls++;

    
        if (n <= 1) {
            return n;
        }


        if (memo[n] != -1) {
            return memo[n];
        }

       
        memo[n] = fibMemoHelper(n - 1)
                + fibMemoHelper(n - 2);

        return memo[n];
    }

   
    public int getNaiveCalls() {
        return naiveCalls;
    }


    public int getMemoCalls() {
        return memoCalls;
    }

   
    public void resetNaiveCalls() {
        naiveCalls = 0;
    }
}
