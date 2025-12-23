class MyThread11 extends Thread{
    public void run(){
        int result = 10/0; // avoid division by zero
    }
    public MyThread11(String name){
        super(name);
    }
}
class MyThread1111 extends Thread {
    public void run() {
        int result = 10/0; // هنا هيتشاف من handler
        System.out.println(result);
    }
    public MyThread1111(String name){
        super(name);
    }
}

class New  {
    public static void main(String[] args){

        Thread.setDefaultUncaughtExceptionHandler((thread , e)->{
            System.out.println(Thread.currentThread().getName() +"Default Thread Will Catch any Thread " + e.getMessage());
        });

        Thread t0 = new MyThread11("t0");

        MyThread1111 t1 = new MyThread1111("t1");
        t1.setUncaughtExceptionHandler((thread , e)->{
            System.out.println(Thread.currentThread().getName() +"UncaughtExceptionHnadler Thread Will Catch any Thread" + e.getMessage());

        });

        t0.start();
        t1.start();

    }
}