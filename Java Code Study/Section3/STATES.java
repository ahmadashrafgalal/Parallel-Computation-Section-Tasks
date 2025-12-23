public class STATES {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> System.out.println("Thread State in Run is -> " + Thread.currentThread().getState()));

        System.out.println("Thread before start -> " + t.getState());

        t.start();
        System.out.println("Thread after start -> " + t.getState());

        t.join();   // throws InterruptedException to prevent implement try-catch like:
//        try {
//            t.join();
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
        System.out.println("Thread after interrupt -> " + t.getState());
    }
}
