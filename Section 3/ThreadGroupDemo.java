
/**
 *
 * @author Salah
 */
public class ThreadGroupDemo {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("---Creating Thread Group Ex1:---");
        
        ThreadGroup group = new ThreadGroup("MyGroup");

        Runnable task = () -> {
            System.out.println(Thread.currentThread().getName() + " in " + 
                               Thread.currentThread().getThreadGroup().getName());
        };

        Thread t1 = new Thread(group, task, "Thread-1");
        Thread t2 = new Thread(group, task, "Thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\n---Creating Thread Group Ex2:---");

        ThreadGroup groupWorkers = new ThreadGroup("Workers");

        Runnable workerTask = () -> {
            System.out.println("Running: " + Thread.currentThread().getName());
            try {
                Thread.sleep(500);
                }
            catch (InterruptedException e) {}
        };

        Thread tWorker1 = new Thread(groupWorkers, workerTask, "Worker-1");
        Thread tWorker2 = new Thread(groupWorkers, workerTask, "Worker-2");

        tWorker1.start();   
        tWorker2.start();   
        
        Thread.sleep(100);
        
        System.out.println("Active Threads in Group: " + groupWorkers.activeCount());
        groupWorkers.list();
    }
}