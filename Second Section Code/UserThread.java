public class UserThread {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            System.out.println("Hello from UserThread " + Thread.currentThread().getName());
        }, "User-Thread");
        t.start();
        System.out.println("Main Thread ends: " + Thread.currentThread().getName());   
    }
}
