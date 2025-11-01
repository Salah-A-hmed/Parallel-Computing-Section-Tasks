/**
 *
 * @author Salah
 */
class WorkerThread extends Thread {
    public void run() {
        System.out.println("Thread started: " + getName());
        int x = 10 / 0; //Arthmetic  Error
        System.out.println("Thread finished."); // 
    }
}

public class SpecificHandlerDemo {
    public static void main(String[] args) {
        WorkerThread t1 = new WorkerThread();
        
        t1.setUncaughtExceptionHandler((thread, exception) -> {
            System.out.println(">>> Specific Error Handler Worked!");
            System.out.println("Exception in " + thread.getName() + ": " + 
            exception.getMessage());
        });

        t1.start();
    }
}