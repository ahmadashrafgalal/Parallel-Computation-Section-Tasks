class Worker_Thread extends Thread {
    public void run() {
        System.out.println("Worker thread started");
        int x = 10 / 0;
    }
}

public class Uncaught_Exception_Handler {
    public static void main(String[] args) {
        Thread worker = new Worker_Thread();

        worker.setUncaughtExceptionHandler((thread, exception) -> {
            System.out.println("Uncaught exception in thread : " + thread.getName() + " : " + exception.getMessage());

        });

        worker.start();
    }
}
