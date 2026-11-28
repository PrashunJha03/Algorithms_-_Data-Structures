package Assigment4;
import java.util.*;

class EvenThread extends Thread {

    
    public void generateEvenNumbers() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(Thread.currentThread().getName()
                    + " - Even: " + i);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

   
    public void run() {
        generateEvenNumbers();
    }
}


class PrimeThread extends Thread {

    
    public void generatePrimeNumbers() {
        for (int i = 2; i <= 50; i++) {

            boolean prime = true;

            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                System.out.println(Thread.currentThread().getName()
                        + " - Prime: " + i);

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    
    public void run() {
        generatePrimeNumbers();
    }
}


public class MultiThreadDemo {

    public static void main(String[] args) {

       
        EvenThread evenThread = new EvenThread();
        PrimeThread primeThread = new PrimeThread();

        
        evenThread.setName("Even-Thread");
        primeThread.setName("Prime-Thread");

      
        evenThread.start();
        primeThread.start();
    }
}
