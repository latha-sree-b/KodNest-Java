import java.util.*;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> list=new ArrayList<>();
         System.out.print("Enter size of array: ");
        int n=sc.nextInt();
        System.out.print("Enter the elements");
        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
        }
       System.out.println("removed element is:"+list.remove(2));
       System.err.println("Enter the index to be remove: ");
       int value=sc.nextInt();
       System.out.println("element removed is : "+list.remove(value));
       System.err.println(list);


    }
}