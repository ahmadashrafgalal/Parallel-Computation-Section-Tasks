class Counter{
    private int counter = 0;
    private int balance = 0;

    public synchronized void inc(){
        counter++;
    }

    public synchronized void dec(){
        counter--;
    }

    public void deposite(double amount){
        synchronized(this){
            balance += amount;
        }
    }

    public static synchronized void log(String m){
        System.out.println(m);
    }
}



public class Synchronization {
}
