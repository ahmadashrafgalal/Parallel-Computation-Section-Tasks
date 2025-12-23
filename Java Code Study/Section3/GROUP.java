public class GROUP {
    public static void main(String[] args) throws InterruptedException {
        ThreadGroup group = new ThreadGroup("group of threads");

        Thread t1 = new Thread(group, () -> System.out.println("Thread "+ Thread.currentThread().getName() + " Group is -> " + Thread.currentThread().getThreadGroup().getName()), "Thread 1");
        Thread t2 = new Thread(group, () -> System.out.println("Thread "+ Thread.currentThread().getName() + " Group is -> " + Thread.currentThread().getThreadGroup().getName()), "Thread 2");

        t1.start();
        t2.start();

//        Thread.sleep(100);

        System.out.println("Thread active in this group is : " + group.activeCount());
        group.list();
    }
}