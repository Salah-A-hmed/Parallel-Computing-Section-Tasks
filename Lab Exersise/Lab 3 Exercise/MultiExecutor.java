import java.util.ArrayList;
import java.util.List;

public class MultiExecutor {

    private final List<Runnable> tasks;

    public MultiExecutor(List<Runnable> tasks) {
        this.tasks = tasks;
    }

    public void executeAll() {
        List<Thread> threads = new ArrayList<>(tasks.size());

        for (Runnable task : tasks) {
            Thread thread = new Thread(task);
            threads.add(thread);
        }

        for (Thread thread : threads) {
            thread.start();
        }
    }

    public static void main(String[] args) {
        List<Runnable> myTasks = new ArrayList<>();

        myTasks.add(() -> System.out.println("Task 1 running by " + Thread.currentThread().getName()));
        myTasks.add(() -> System.out.println("Task 2 running by " + Thread.currentThread().getName()));
        myTasks.add(() -> System.out.println("Task 3 running by " + Thread.currentThread().getName()));

        MultiExecutor executor = new MultiExecutor(myTasks);
        executor.executeAll();
    }
}