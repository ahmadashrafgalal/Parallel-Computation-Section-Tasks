public class Daemon {

    public static void main(String[] args) {

        Thread daemon = new Thread(() -> {
            while (true) {
                System.out.println("Daemon thread running...");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        daemon.setDaemon(true);   // ← ده المهم!
        daemon.start();

        // User thread (main) بيشتغل شوية وبعدين يخرج
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Main thread finished!");
    }

}
