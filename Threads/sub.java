package Threads;

public class sub implements Runnable{
    int a,b;
    sub(int a,int b){
        this.a=a;
        this.b=b;
    }

    @Override
    public void run() {
        try{
            Thread.sleep(3000);
        }
        catch(InterruptedException e){
            System.out.println(e);
        }
        System.out.println("Difference of "+a+" and "+b+" is "+(a-b));
    }
}
