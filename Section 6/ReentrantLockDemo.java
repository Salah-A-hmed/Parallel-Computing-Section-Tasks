import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {
    // إنشاء القفل
    private static final Lock lock = new ReentrantLock();

    public static void accessResource(String threadName) {
        lock.lock(); // غلق القفل (حجز المورد)
        try {
            System.out.println(threadName + " is working...");
            Thread.sleep(1000); // محاكاة عمل
            System.out.println(threadName + " finished.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // مهم جداً: فك القفل في finally لضمان تنفيذه
            lock.unlock(); 
        }
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> accessResource("Thread-1"));
        Thread t2 = new Thread(() -> accessResource("Thread-2"));
        Thread t3 = new Thread(() -> accessResource("Thread-3"));

        t1.start();
        t2.start();
        t3.start();
    }
}