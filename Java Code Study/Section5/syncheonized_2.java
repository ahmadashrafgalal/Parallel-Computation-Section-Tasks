class Counter1 {
    int count = 0;

    public void doWork() {

        // جزء مش محتاج synchronization
        System.out.println(Thread.currentThread().getName() + " started");

        // الجزء المهم اللي فيه تعديل على shared variable
        synchronized (this) {
            count++;
            System.out.println(Thread.currentThread().getName() + " count = " + count);
        }

        // جزء بعد الـ critical section
        System.out.println(Thread.currentThread().getName() + " finished");
    }
}

public class syncheonized_2 {
    public static void main(String[] args) {
        Counter1 c = new Counter1();

        Thread t1 = new Thread(() -> {
            c.doWork();
            c.doWork();
        });
        Thread t2 = new Thread(() -> {
            c.doWork();
            c.doWork();
        });

        t1.start();
        t2.start();
    }
}
