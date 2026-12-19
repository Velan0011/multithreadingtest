package multithreading;

class ExamResult {
    private boolean published = false;
    private String resultText = "";

    public synchronized void waitForResult(String studentName) {
        while (!published) {
            try {
                System.out.println(studentName + " is waiting for results...");
                wait();
            } catch (InterruptedException e) {
                System.out.println(studentName + " interrupted.");
            }
        }
        System.out.println(studentName + " received result: " + resultText);
    }

    public synchronized void publishResult(String result) {
        System.out.println("Teacher: Publishing exam results...");
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.out.println("Teacher interrupted.");
        }
        this.resultText = result;
        this.published = true;
        System.out.println("Teacher: Notifying all students...");
        notifyAll();
    }
}

public class ExamResultDemo {
    public static void main(String[] args) {
        ExamResult examResult = new ExamResult();

        Thread s1 = new Thread(() -> examResult.waitForResult("Student 1"));
        Thread s2 = new Thread(() -> examResult.waitForResult("Student 2"));
        Thread s3 = new Thread(() -> examResult.waitForResult("Student 3"));

        s1.start();
        s2.start();
        s3.start();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Thread teacher = new Thread(() -> examResult.publishResult("Pass"));
        teacher.start();
    }
}