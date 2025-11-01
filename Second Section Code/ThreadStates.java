public class ThreadStates {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            System.out.println("State inside run(): " + Thread.currentThread().getState());
        });

        // State 1 : NEW
        System.out.println("State after creation: " + t1.getState());

        // State 2 : RUNNABLE
        t1.start();
        System.out.println("State after start(): " + t1.getState());

        // wait unti;; the thread t1 finishes
        t1.join();

        // State 3 : TERMINATED
        System.out.println("State after completion: " + t1.getState());
    }
}