/**
 *
 * @author Salah
 */
public class RaceConditionExample {

    static int counter = 0; //(Shared resource)

    static class MyTask implements Runnable {
        public void run() {
            for (int i = 0; i < 5000; i++) {
                int current = counter;

                try
                {
                    Thread.sleep(0, 1);
                }
                catch (InterruptedException e)
                {
                    e.printStackTrace();
                }
                
                int updated = current + 1; 
                
                counter = updated; 
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new MyTask(), "Thread-1");
        Thread t2 = new Thread(new MyTask(), "Thread-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Final counter value: " + counter);
        System.out.println("Expected value was: 10000");
    }
}