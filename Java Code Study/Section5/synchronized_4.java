class Shared {
    public synchronized void waitingThread() {
        System.out.println(Thread.currentThread().getName() + ": Entered and waiting...");
        try {
            wait();  // releases the lock and waits
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + ": Woke up and reacquired the lock!");
    }

    public synchronized void notifyingThread() {
        System.out.println(Thread.currentThread().getName() + ": Entered, will notify after 2 sec");
        try {
            Thread.sleep(2000);  // simulate some work
        } catch (InterruptedException e) {}
        notify();  // wakes up one waiting thread
        System.out.println(Thread.currentThread().getName() + ": Notified waiting thread");
    }
}

public class synchronized_4 {
    public static void main(String[] args) {
        Shared obj = new Shared();

//        Thread t1 = new Thread(obj::waitingThread, "T1");
        Thread t1 = new Thread(() -> obj.waitingThread(), "T1");
        Thread t2 = new Thread(obj::notifyingThread, "T2");

        t1.start();
        t2.start();
    }
}
