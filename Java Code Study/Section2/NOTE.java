class MyThread2 extends Thread {
    public void run() {
        System.out.println("Thread is running...");
    }
}
public class NOTE {
    public static void main(String[] args) {
        MyThread2 t = new MyThread2();
        t.run();   // مجرد استدعاء عادي، مش Thread جديد
        System.out.println("Main thread running...");
    }
}
