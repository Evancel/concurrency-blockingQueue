import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;

public class BlockingQueue<T> {

    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;

    public BlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    public synchronized void enqueue(T item) throws InterruptedException {
        Objects.requireNonNull(item, "Null elements are not allowed");

        while (queue.size() == capacity) {
            System.out.println("Queue is full. Producer is waiting...");
            wait();
        }

        queue.add(item);
        System.out.println("Item added to queue: " + item + ", size = " + queue.size());

        notifyAll();
    }

    public synchronized T dequeue() throws InterruptedException {
        while(queue.isEmpty()) {
            System.out.println("Queue is empty. Consumer is waiting...");
            wait();
        }

        T item = queue.poll();
        System.out.println("Item retrieved from queue: " + item + ", size = " + queue.size());

        notifyAll();

        return item;
    }

    public synchronized int size() {
        return queue.size();
    }
}