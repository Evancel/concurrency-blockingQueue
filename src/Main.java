public class Main {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new BlockingQueue<>(2);

        Thread producer = new Thread(() -> {
            try {
                queue.enqueue(1);
                queue.enqueue(2);
                queue.enqueue(3); // здесь producer может заблокироваться, если consumer ещё не забрал элемент
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Producer interrupted");
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                Thread.sleep(3000);

                queue.dequeue();
                queue.dequeue();
                queue.dequeue();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer interrupted");
            }
        });

        producer.start();
        consumer.start();

        System.out.println("Main: waiting for producer and consumer...");

        try {
            producer.join();
            System.out.println("Main: producer finished");

            consumer.join();
            System.out.println("Main: consumer finished");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main interrupted");
        }

        System.out.println("Main: all threads finished");
    }
}