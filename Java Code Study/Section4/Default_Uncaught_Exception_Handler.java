public class Default_Uncaught_Exception_Handler {
    public static void main(String[] args) {
        Thread.setDefaultUncaughtExceptionHandler((thread, exception) -> {
            System.out.println("Global handler caught exception in thread : " + thread.getName() + " : " + exception.getMessage() );
        });

        Thread t1 = new Thread(()->{
            throw new RuntimeException("Thread Crashed");
        });
        Thread t2 = new Thread(()->{
            throw new RuntimeException("Civision by zero");
        });

        t1.start();
        t2.start();
    }
}
