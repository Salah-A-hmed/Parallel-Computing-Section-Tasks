import java.util.LinkedList;
import java.util.Queue;

class SharedBuffer {
    private final Queue<String> queue = new LinkedList<>();
    private final int capacity;

    public SharedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void produce(String item) throws InterruptedException {
        while (queue.size() == capacity) {
            System.out.println("Queue is Full. Producer is waiting...");
            wait();
        }
        
        queue.add(item);
        System.out.println("Produced: " + item);
        
        notifyAll();
    }

    public synchronized String consume() throws InterruptedException {
        while (queue.isEmpty()) {
            System.out.println("Queue is Empty. Consumer is waiting...");
            wait();
        }

        String item = queue.poll();
        System.out.println("Consumed: " + item);
        
        notifyAll();
        return item;
    }
}

public class ProducerConsumerWaitNotify {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer(5);

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    buffer.produce("Message " + i);
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Producer");

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    buffer.consume();
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Consumer");

        producer.start();
        consumer.start();
    }
}