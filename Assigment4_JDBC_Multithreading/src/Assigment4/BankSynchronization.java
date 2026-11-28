package Assigment4;

class Account {

    private int balance = 10000;

 
    public synchronized void upiPayment(int amount) {

        System.out.println(Thread.currentThread().getName()
                + " is making UPI payment of Rs." + amount);

        if (balance >= amount) {
            balance = balance - amount;

            System.out.println("UPI Payment Successful");
            System.out.println("Balance after UPI payment: Rs." + balance);
        } else {
            System.out.println("UPI Payment Failed - Insufficient Balance");
        }

        System.out.println();
    }

    
    public synchronized void atmWithdrawal(int amount) {

        System.out.println(Thread.currentThread().getName()
                + " is withdrawing Rs." + amount);

        if (balance >= amount) {
            balance = balance - amount;

            System.out.println("ATM Withdrawal Successful");
            System.out.println("Balance after ATM withdrawal: Rs." + balance);
        } else {
            System.out.println("ATM Withdrawal Failed - Insufficient Balance");
        }

        System.out.println();
    }

   
    public void displayBalance() {
        System.out.println("Final Account Balance: Rs." + balance);
    }
}



class UPIThread extends Thread {

    Account account;

    UPIThread(Account account) {
        this.account = account;
    }

    public void run() {
        account.upiPayment(2000);
    }
}



class ATMThread extends Thread {

    Account account;

    ATMThread(Account account) {
        this.account = account;
    }

    public void run() {
        account.atmWithdrawal(3000);
    }
}



public class BankSynchronization {

    public static void main(String[] args) {

        
        Account account = new Account();

        
        UPIThread t1 = new UPIThread(account);
        ATMThread t2 = new ATMThread(account);

        
        t1.setName("Thread-1 (UPI)");
        t2.setName("Thread-2 (ATM)");

      
        t1.start();
        t2.start();

      
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        
        account.displayBalance();
    }
}
