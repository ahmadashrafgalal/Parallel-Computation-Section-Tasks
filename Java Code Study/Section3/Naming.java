class MyThread3 extends  Thread{
    public MyThread3(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("The Thread Called is -> " + this.getName());
    }
}

public class Naming {
    public static void main(String[] args) {
        Thread t =  new MyThread3("My First Thread");
        // t.setName("lalalalalala");
        System.out.println("The Thread Called is -> " + t.getName());
        t.start();
    }
}
