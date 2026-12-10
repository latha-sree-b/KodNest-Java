package Threads;

public class mul implements Runnable{
    int a,b;
    mul(int a,int b){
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
        System.out.println("Product of "+a+" and "+b+" is "+(a*b));
    }
}
