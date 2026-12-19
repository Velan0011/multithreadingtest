package multithreading;

class OnlineOrder extends Thread {
    @Override
    public void run() {
        System.out.println("Processing order...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Order interrupted.");
        }
        System.out.println("Order processing completed.");
    }
}

public class OrderLifeCycle {
    public static void main(String[] args) throws InterruptedException {
        OnlineOrder orderThread = new OnlineOrder();
        System.out.println("State after creation: " + orderThread.getState());

        orderThread.start();
        System.out.println("State after start(): " + orderThread.getState());

        Thread.sleep(500);
        System.out.println("State while sleeping: " + orderThread.getState());

        orderThread.join();
        System.out.println("State after completion: " + orderThread.getState());
    }
}