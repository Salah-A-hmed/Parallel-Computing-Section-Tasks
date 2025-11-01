/**
 *
 * @author Salah
 */
// اسم الملف: ThreadStateDemo.java
public class ThreadStateDemo {

    public static void main(String[] args) throws InterruptedException {

        Runnable task = () -> {
            try {
                System.out.println("State inside run(): " + Thread.currentThread().getState());
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Thread t1 = new Thread(task);

        System.out.println("Before start(): " + t1.getState());

        t1.start();

        System.out.println("After start(): " + t1.getState());

        t1.join();

        System.out.println("After completion: " + t1.getState());
    }
}