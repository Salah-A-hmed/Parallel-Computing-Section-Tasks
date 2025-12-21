import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Section7Examples {

    // --- مثال 1: ReadWriteLock ---
    static class SharedData {
        private int data = 0;
        private final ReadWriteLock rwLock = new ReentrantReadWriteLock();

        public void read() {
            rwLock.readLock().lock(); // قفل القراءة (يسمح بأكثر من Thread)
            try {
                System.out.println(Thread.currentThread().getName() + " is reading: " + data);
                Thread.sleep(500);
            } catch (InterruptedException e) { e.printStackTrace(); } 
            finally { rwLock.readLock().unlock(); }
        }

        public void write(int value) {
            rwLock.writeLock().lock(); // قفل الكتابة (يمنع الجميع)
            try {
                System.out.println(Thread.currentThread().getName() + " is writing: " + value);
                this.data = value;
                Thread.sleep(1000);
            } catch (InterruptedException e) { e.printStackTrace(); } 
            finally { rwLock.writeLock().unlock(); }
        }
    }

    // --- مثال 2: Condition (Simple Queue) ---
    static class ConditionQueue {
        private final Lock lock = new ReentrantLock();
        private final Condition itemAdded = lock.newCondition(); // بديل notify
        private boolean hasData = false;

        public void waitForData() throws InterruptedException {
            lock.lock();
            try {
                while (!hasData) {
                    System.out.println("Waiting for data...");
                    itemAdded.await(); // بديل wait
                }
                System.out.println("Data received!");
            } finally { lock.unlock(); }
        }

        public void addData() {
            lock.lock();
            try {
                hasData = true;
                System.out.println("Data added!");
                itemAdded.signal(); // بديل notify
            } finally { lock.unlock(); }
        }
    }

    public static void main(String[] args) {
        // تشغيل مثال ReadWriteLock
        SharedData shared = new SharedData();
        new Thread(() -> shared.read(), "Reader-1").start();
        new Thread(() -> shared.read(), "Reader-2").start();
        new Thread(() -> shared.write(100), "Writer").start();
    }
}