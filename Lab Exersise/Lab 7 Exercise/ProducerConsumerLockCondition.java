import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class SharedBufferLock {
    private final Queue<String> queue = new LinkedList<>();
    private final int capacity;
    
    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public SharedBufferLock(int capacity) {
        this.capacity = capacity;
    }

    public void produce(String item) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                System.out.println("Queue is Full. Producer waiting...");
                notFull.await();
            }

            queue.add(item);
            System.out.println("Produced: " + item);

            notEmpty.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public String consume() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                System.out.println("Queue is Empty. Consumer waiting...");
                notEmpty.await();
            }

            String item = queue.poll();
            System.out.println("Consumed: " + item);

            notFull.signalAll();
            return item;
        } finally {
            lock.unlock();
        }
    }
}

public class ProducerConsumerLockCondition {
    public static void main(String[] args) {
        SharedBufferLock buffer = new SharedBufferLock(5);

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    buffer.produce("Msg-" + i);
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    buffer.consume();
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        producer.start();
        consumer.start();
    }
}