import java.util.LinkedList;
import java.util.Queue;

class ProducerConsumerExample {

    private final Queue<String> buffer = new LinkedList<>();
    private final int CAPACITY = 5;

    // Producer class
    class Producer extends Thread {
        private final String name;

        Producer(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            int messageCount = 0;
            try {
                while (true) {
                    produce("Message-" + messageCount++);
                    Thread.sleep((int)(Math.random() * 1000)); // Simulate production time
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        private void produce(String message) throws InterruptedException {
            synchronized (buffer) {
                while (buffer.size() == CAPACITY) {
                    buffer.wait(); // wait if buffer is full
                }
                buffer.add(message);
                System.out.println(name + " produced: " + message);
                buffer.notifyAll(); // notify consumers
            }
        }
    }

    // Consumer class
    class Consumer extends Thread {
        private final String name;

        Consumer(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    String message = consume();
                    Thread.sleep((int)(Math.random() * 1500)); // Simulate consumption time
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        private String consume() throws InterruptedException {
            synchronized (buffer) {
                while (buffer.isEmpty()) {
                    buffer.wait(); // wait if buffer is empty
                }
                String message = buffer.poll();
                System.out.println(name + " consumed: " + message);
                buffer.notifyAll(); // notify producers
                return message;
            }
        }
    }

    public static void main(String[] args) {
        ProducerConsumerExample example = new ProducerConsumerExample();

        // إنشاء أكثر من producer و consumer
        Producer producer1 = example.new Producer("Producer1");
        Producer producer2 = example.new Producer("Producer2");
        Consumer consumer1 = example.new Consumer("Consumer1");
        Consumer consumer2 = example.new Consumer("Consumer2");

        // بدء جميع الخيوط
        producer1.start();
        producer2.start();
        consumer1.start();
        consumer2.start();
    }
}
