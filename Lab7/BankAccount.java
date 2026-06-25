package Lab7;

public class BankAccount {
    public int balance;

    BankAccount(int a) {
        this.balance = a;
    }

    void withdraw(int amount) {
        synchronized (this) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println(Thread.currentThread().getName() +
                        " withdrew " + amount + " | Remaining: " + balance);
            } else {
                System.out.println(Thread.currentThread().getName() +
                        " Insufficient Balance");
            }
        }
    }
}

class MyThread extends Thread {
    BankAccount b;
    int amt;

    MyThread(BankAccount b, int amt) {
        this.b = b;
        this.amt = amt;
    }

    public void run() {
        b.withdraw(amt);
    }
}

class Test {
    public static void main(String[] args) {

        BankAccount b = new BankAccount(5000); // SAME object

        MyThread t1 = new MyThread(b, 4000);
        MyThread t2 = new MyThread(b, 2000);

        t1.start();
        t2.start();
    }
} 
    

