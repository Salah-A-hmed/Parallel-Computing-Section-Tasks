/**
 *
 * @author Salah
 */
public class DaemonThreadExample {

    public static void main(String[] args) throws InterruptedException {

        Runnable task = () -> {
            try {
                while (true)
                {
                    System.out.println("Daemon thread running: " + 
                    Thread.currentThread().getName());
                    Thread.sleep(500);
                }
                }
            catch (InterruptedException e)
                {
                System.out.println("Daemon interrupted"); 
                }
        };

        Thread daemon = new Thread(task, "MyDaemonThread"); 
        daemon.setDaemon(true); 
        daemon.start();
        
        Thread.sleep(1000); 

        System.out.println("Main thread ends: " + Thread.currentThread().getName());

        System.out.println(">>> The program will Stop Immediatly and The Daemon Thread will Stop.");
    }
}