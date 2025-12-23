//public class Race_Condition {
//    static int count = 0;
//
//    static class Mytask implements Runnable {
//        @Override
//        public void run() {
//            for(int i = 0; i < 10; i++) {
//                int current = count;
//                try{
//                    Thread.sleep(10);
//                }catch(Exception e){
//                    throw new RuntimeException(e);
//                }
//                int update = ++count;
//                System.out.println(Thread.currentThread().getName() + "\t Update : " + update + "\t Current : " + current);
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        Thread t1 = new Thread(new Mytask(), "t1");
//        Thread t2 = new Thread(new Mytask(), "t2");
//
//        t1.start();
//        t2.start();
//    }
//
//}
public class Race_Condition {
    static int counter = 0; // Shared resource
    static final Object lock = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(new MyTask(), "Thread-1");
        Thread t2 = new Thread(new MyTask(), "Thread-2");

        t1.start();
        t2.start();
    }

    static class MyTask implements Runnable {

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {

                synchronized (lock  ) {   // ⬅️ هنا السر
                    int current = counter;

                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                    int updated = ++counter;

                    System.out.println(Thread.currentThread().getName()
                            + " → Current: " + current + ", Updated: " + updated);
                }

            }
        }
    }
}