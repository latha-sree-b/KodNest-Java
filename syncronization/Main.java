package syncronization;

public class Main{
    public static void main(String[] args){
        Restaurant r=new Restaurant();
        Consumer c=new Consumer(r);
        Producer p=new Producer(r);
        c.start();
        p.start();
    }
}