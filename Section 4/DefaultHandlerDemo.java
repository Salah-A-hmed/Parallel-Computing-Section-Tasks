/**
 *
 * @author Salah
 */

public class DefaultHandlerDemo {
    public static void main(String[] args) {

        Thread.setDefaultUncaughtExceptionHandler((thread, exception) -> {
            System.out.println(">>> Default Error Handler Worked!");
            System.out.println("Global handler caught exception in: " + 
                               thread.getName());
            System.out.println("Error: " + exception.getMessage());
            System.out.println("--------------------");
        });

        Thread t1 = new Thread(() -> {
            System.out.println("t1 running...");
            throw new RuntimeException("Thread crashed!");
        }, "Thread-t1");

        Thread t2 = new Thread(() -> {
            System.out.println("t2 running...");
            throw new ArithmeticException("Division by zero!");
        }, "Thread-t2");

        t1.start();
        t2.start();
    }
}