package practicals;

public class ProducerConsumer {
    private static class SharedBuffer {
        private int data;
        private boolean available = false;

        public synchronized void produce(int value) throws InterruptedException {
            while (available) {
                wait();
            }
            data = value;
            available = true;
            System.out.println("Produced: " + data);
            notifyAll();
        }

        public synchronized void consume() throws InterruptedException {
            while (!available) {
                wait();
            }
            System.out.println("Consumed: " + data);
            available = false;
            notifyAll();
        }
    }

    private static class Producer extends Thread {
        private final SharedBuffer buffer;

        Producer(SharedBuffer buffer) {
            this.buffer = buffer;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static class Consumer extends Thread {
        private final SharedBuffer buffer;

        Consumer(SharedBuffer buffer) {
            this.buffer = buffer;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SharedBuffer buffer = new SharedBuffer();
        Thread producer = new Producer(buffer);
        Thread consumer = new Consumer(buffer);

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("Producer-Consumer completed.");
    }
}
