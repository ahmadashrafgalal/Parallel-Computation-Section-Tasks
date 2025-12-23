class worker extends Thread {
    public void run() {
        try {
            System.out.println("Thread "+ Thread.currentThread().getName() + " is running");
            int r = 10 / 0 ;
        }catch (Exception e) {
            System.out.println("Thread "+ Thread.currentThread().getName() + " Caught" + e);
        }
        System.out.println("Thread "+ Thread.currentThread().getName() + " Finished");

    }
}

public class EXCEPTIONS_TRY_CATCH {
    public static void main(String[] args) {
        worker w1 = new worker();
        worker w2 = new worker();
        worker w3 = new worker();

        w1.start();
        w2.start();
        w3.start();

    }
}
