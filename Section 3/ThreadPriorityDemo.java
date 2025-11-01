/**
 *
 * @author Salah
 */
public class ThreadPriorityDemo {

    public static void main(String[] args) {

        Runnable task1 = () -> System.out.println("Thread 1 Priority: " + 
        Thread.currentThread().getPriority());
        
        Runnable task2 = () -> System.out.println("Thread 2 Priority: " + 
        Thread.currentThread().getPriority());

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.setPriority(Thread.MIN_PRIORITY);  
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
    }
}