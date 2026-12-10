package Threads;

public class div implements Runnable{
    int a,b;
    div(int a,int b){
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
        System.out.println("Division of "+a+" and "+b+" is "+(a/b));
    }
}
