public class Naming2_Runnable {
    public static void main(String[] args) {
          Runnable t = () -> System.out.println("Running in: " + Thread.currentThread().getName());
//        Runnable t = new Runnable() {
//            public void run() {
//                System.out.println("Running in: " + Thread.currentThread().getName());
//            }
//        };
        Thread testThread = new Thread(t, "Runnable Thread");
        testThread.start();
    }
}
