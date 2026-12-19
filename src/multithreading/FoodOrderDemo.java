package multithreading;

class FoodOrder {
    private boolean isReady = false;

    public synchronized void collectFood() {
        while (!isReady) {
            try {
                System.out.println("Customer: Food is not ready yet. Waiting...");
                wait();
            } catch (InterruptedException e) {
                System.out.println("Customer interrupted.");
            }
        }
        System.out.println("Customer: Notification received! Collecting the food.");
    }

    public synchronized void prepareFood() {
        System.out.println("Chef: Preparing the food...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Chef interrupted.");
        }
        isReady = true;
        System.out.println("Chef: Food is ready! Notifying customer...");
        notify();
    }
}

public class FoodOrderDemo {
    public static void main(String[] args) {
        FoodOrder order = new FoodOrder();

        Thread customer = new Thread(() -> order.collectFood());
        Thread chef = new Thread(() -> order.prepareFood());

        customer.start();
        chef.start();
    }
}