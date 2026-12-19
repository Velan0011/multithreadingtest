package multithreading;

class CompanyStore {
    private int stock = 0;

    public synchronized void consume(String consumerName) {
        while (stock == 0) {
            try {
                System.out.println(consumerName + " waiting: no product available.");
                wait();
            } catch (InterruptedException e) {
                System.out.println(consumerName + " interrupted.");
            }
        }
        stock--;
        System.out.println(consumerName + " consumed 1 product. Remaining stock: " + stock);
    }

    public synchronized void produceOne(String productName) {
        stock++;
        System.out.println("Producer produced " + productName + ". Stock: " + stock);
        notify();
    }

    public synchronized void produceBatchAndNotifyAll(int count) {
        stock += count;
        System.out.println("Producer produced batch of " + count + " products. Stock: " + stock);
        notifyAll();
    }
}

public class ProducerConsumerDemo {
    public static void main(String[] args) throws InterruptedException {
        CompanyStore store = new CompanyStore();

        Thread c1 = new Thread(() -> store.consume("Consumer-1"));
        Thread c2 = new Thread(() -> store.consume("Consumer-2"));
        Thread c3 = new Thread(() -> store.consume("Consumer-3"));

        c1.start();
        c2.start();
        c3.start();

        Thread.sleep(500);

        Thread producerSingle = new Thread(() -> {
            store.produceOne("Item-A");
        });
        producerSingle.start();
        producerSingle.join();

        Thread.sleep(1000);

        Thread producerBatch = new Thread(() -> {
            store.produceBatchAndNotifyAll(2);
        });
        producerBatch.start();

        c1.join();
        c2.join();
        c3.join();
        producerBatch.join();

        System.out.println("All consumers finished.");
    }
}