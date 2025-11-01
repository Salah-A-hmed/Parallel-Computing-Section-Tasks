
/**
 *
 * @author Salah
 */
public class UserThreadExample {

    public static void main(String[] args) {
        
        Runnable task = () -> {
            try {
                System.out.println("Inside user thread: " + Thread.currentThread().getName());
                System.out.println("... User thread working for 2 seconds ...");
                Thread.sleep(2000); 
                System.out.println("... User thread finished.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        Thread t = new Thread(task, "UserThread-1");
        t.start();

        System.out.println("Main thread ends: " + Thread.currentThread().getName());
        
        System.out.println(">>> The program will remain running and wait for the User Thread to finish.");
    }
}