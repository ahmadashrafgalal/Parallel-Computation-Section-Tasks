class SafeCounter {
    static int x = 0;

    public static synchronized void increment() {
        System.out.println(Thread.currentThread().getName() + " ENTER");
        try { Thread.sleep(1000); } catch (Exception e) {}

        x++;
        System.out.println(Thread.currentThread().getName() + " EXIT x = " + x);
    }
}

public class synchronized_3 {
    public static void main(String[] args) {

        SafeCounter obj1 = new SafeCounter();
        SafeCounter obj2 = new SafeCounter();

        Thread t1 = new Thread(() -> obj1.increment(), "T1");
        Thread t2 = new Thread(() -> obj2.increment(), "T2");

        t1.start();
        t2.start();
    }
}
