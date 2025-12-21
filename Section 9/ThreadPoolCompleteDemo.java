import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ThreadPoolCompleteDemo {

    public static void main(String[] args) {
        System.out.println("--- 1. Fixed Thread Pool Example ---");
        
        // 1. إنشاء Pool يحتوي على 3 عمال (Threads) فقط
        // حتى لو أرسلنا 5 مهام، سيتم تنفيذ 3 ثم الـ 2 الباقيين
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // إرسال 5 مهام
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            executor.execute(() -> {
                System.out.println("Task " + taskId + " is running by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000); // محاكاة عمل
                } catch (InterruptedException e) { e.printStackTrace(); }
            });
        }

        // إغلاق الـ Pool (لن يستقبل مهام جديدة، وسينتظر انتهاء الحالية)
        executor.shutdown();


        System.out.println("\n--- 2. Scheduled Thread Pool Example ---");
        
        // 2. إنشاء Pool للمهام المجدولة (المؤقتة)
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        System.out.println("Scheduling task to run after 2 seconds...");
        
        // جدولة مهمة لتعمل مرة واحدة بعد ثانيتين
        scheduler.schedule(() -> {
            System.out.println(">>> Delayed Task Executed!");
        }, 2, TimeUnit.SECONDS);

        // جدولة مهمة متكررة (تعمل كل ثانية)
        scheduler.scheduleAtFixedRate(() -> {
            System.out.println(">>> Periodic Task running...");
        }, 1, 1, TimeUnit.SECONDS);
        
        // (للغرض التعليمي فقط) سنوقف المجدول بعد 5 ثواني لكي ينتهي البرنامج
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {}
        
        System.out.println("Shutting down scheduler...");
        scheduler.shutdown();
    }
}