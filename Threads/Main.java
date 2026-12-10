package Threads;
import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        add add=new add(a,b);
        sub sub=new sub(a,b);
        mul mul=new mul(a,b);
        div div=new div(a,b);
        
        Thread t1=new Thread(add);
        Thread t2=new Thread(sub);
        Thread t3=new Thread(mul);
        Thread t4=new Thread(div);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
    
}
