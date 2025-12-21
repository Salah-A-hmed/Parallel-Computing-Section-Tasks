import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Section8Examples {

    // 1. Semaphore: للتحكم في عدد الـ Threads المسموح لها بالدخول
    static Semaphore semaphore = new Semaphore(2); // يسمح لـ 2 threads فقط

    // 2. AtomicInteger: لعمليات حسابية آمنة بدون synchronized
    static AtomicInteger atomicCounter = new AtomicInteger(0);

    // 3. Volatile: لضمان رؤية المتغير فوراً بين الـ Threads
    static volatile boolean keepRunning = true;

    static class Worker extends Thread {
        public Worker(String name) { super(name); }

        public void run() {
            try {
                System.out.println(getName() + " waiting to enter...");
                semaphore.acquire(); // طلب إذن الدخول
                
                System.out.println(getName() + " Entered!");
                
                // زيادة العداد الذري
                int currentVal = atomicCounter.incrementAndGet();
                System.out.println(getName() + " incremented counter to: " + currentVal);
                
                Thread.sleep(2000); // محاكاة عمل

            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                System.out.println(getName() + " Leaving.");
                semaphore.release(); // الخروج وإرجاع الإذن
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // تشغيل 4 threads، لكن السيمفور سيسمح لـ 2 فقط بالعمل معاً
        new Worker("Worker-1").start();
        new Worker("Worker-2").start();
        new Worker("Worker-3").start();
        new Worker("Worker-4").start();
        
        // مثال Volatile بسيط
        new Thread(() -> {
            while(keepRunning) { /* Loop untill flag changes */ }
            System.out.println("Volatile flag changed, Thread stopped.");
        }).start();

        Thread.sleep(100);
        keepRunning = false; // التغيير هنا سيراه الـ Thread الآخر فوراً
    }
}