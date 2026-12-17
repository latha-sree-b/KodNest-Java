import java.util.*;
class Main1{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);

	List<String> passengers=new LinkedList<String>();
	int n=sc.nextInt();
	for(int i=0;i<n;i++){
	 passengers.add(sc.next());
	}
	for(int i=0;i<n;i++){
        System.out.println(passengers.get(i));
    }
    String newpass=sc.next();
    passengers.add(0,newpass);

	}
}