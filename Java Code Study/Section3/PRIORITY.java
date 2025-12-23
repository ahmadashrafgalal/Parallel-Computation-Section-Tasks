public class PRIORITY {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> System.out.println("Thread "+ Thread.currentThread().getName() + " PRIORITY is -> " + Thread.currentThread().getPriority()));

        Runnable r1 = () -> System.out.println("Thread "+ Thread.currentThread().getName() + " PRIORITY is -> " + Thread.currentThread().getPriority());
        Thread t2 = new Thread(r1);

        t1.setName("t1");
        t2.setName("t2");

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();

    }
}
