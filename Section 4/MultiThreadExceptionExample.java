/**
 *
 * @author Salah
 */
// اسم الملف: MultiThreadExceptionExample.java

// [cite: 12]
class Worker extends Thread {
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " started.");
            
            if (Thread.currentThread().getName().equals("Thread-1"))
            {
                System.out.println("Thread-1 will make an intentional Error...");
                int result = 100 / 0;
            }
            else
            {
                System.out.println(Thread.currentThread().getName() + " Working well.");
                Thread.sleep(500);
            }

        } catch (Exception e) {
            System.out.println(Thread.currentThread().getName() + " caught: " + e.getMessage());
        }
        System.out.println(Thread.currentThread().getName() + " finished.");
    }
}

public class MultiThreadExceptionExample {
    public static void main(String[] args) {
        Worker t1 = new Worker();
        Worker t2 = new Worker();
        Worker t3 = new Worker();

        t1.setName("Thread-1");
        t2.setName("Thread-2");
        t3.setName("Thread-3");

        t1.start();
        t2.start();
        t3.start();
    }
}