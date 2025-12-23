class SafeData {
    int x = 0;

    public synchronized void increment() {
            x++;
            System.out.println("x Now : " + x);
    }
}

public class synchronized_1 {
    public static void main(String[] args) {
        SafeData data = new SafeData();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                data.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                data.increment();
            }
        });

        t1.start();
        t2.start();
    }
}
