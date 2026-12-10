package Threads;

public class add implements Runnable{
    int a,b;
    
    add(int a,int b){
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
        System.out.println("Sum of "+a+" and "+b+" is "+(a+b));
    }
}
