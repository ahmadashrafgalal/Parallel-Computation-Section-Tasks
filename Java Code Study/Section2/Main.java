// MyThread.java
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("MyThread running...");
    }
}

// MyRunnable.java
class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("MyRunnable running...");
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        // MyThread example
        Thread t1 = new MyThread();
        t1.start();

        // MyRunnable example
        // way 1
        //  Thread t2 = new Thread(new MyRunnable());
        //  t2.start();

        // way 2
        Runnable t = new MyRunnable();
        Thread t2 = new Thread(t);
        t2.start();
    }
}