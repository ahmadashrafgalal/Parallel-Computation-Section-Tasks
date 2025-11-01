public class DaemonThread {
    public static void main(String[] args) {
        Thread daemonThread = new Thread(() -> {
            try {
                while (true) {
                    System.out.println("Daemon Thread is running: " + Thread.currentThread().getName());
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Daemon Thread interrupted");
            }
        }, "Daemon-Thread");

        daemonThread.setDaemon(true); 
        daemonThread.start();
        System.out.println("Main Thread is ending: " + Thread.currentThread().getName());
    }
}
