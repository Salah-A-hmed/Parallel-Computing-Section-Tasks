// اسم الملف: ThreadNamingDemo.java
public class ThreadNamingDemo {

    public static void main(String[] args) throws InterruptedException {
        
        System.out.println("---Naming During Thread Creation ex1:---");
        Thread t1 = new Thread("MyFirstThread");
        t1.start();
        System.out.println("Thread Name: " + t1.getName());
        // -----------
        Thread.sleep(100);
        System.out.println("\n---Naming Using setName() ---");

        Thread t2 = new Thread(); 
        t2.setName("Worker Thread-1"); 
        t2.start(); 
        System.out.println("Thread Name: " + t2.getName());

        // -----------
        Thread.sleep(100);
        System.out.println("\n---Naming Thread with Runnable ---");

        Runnable task = () -> System.out.println("Running in: " + Thread.currentThread().getName());
        
        Thread t3 = new Thread(task, "RunnableThread"); 
        t3.start();
    }
}