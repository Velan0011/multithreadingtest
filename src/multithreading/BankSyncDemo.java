package multithreading;
class BankAccount {
    private int balance = 5000;

    public synchronized void withdraw(int amount, String threadName) {
        System.out.println(threadName + " is trying to withdraw Rs." + amount);
        if (balance >= amount) {
            balance -= amount;
            System.out.println(threadName + " successfully withdrew Rs." + amount);
        } else {
            System.out.println("Insufficient balance for " + threadName + ". Available: Rs." + balance);
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class BankSyncDemo {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw(4000, "Thread-1"));
        Thread t2 = new Thread(() -> account.withdraw(4000, "Thread-2"));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance: Rs." + account.getBalance());
    }
}
