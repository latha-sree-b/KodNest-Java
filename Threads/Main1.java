package Threads;

import java.util.*;
class Main1{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);

	List<String> passengers=new LinkedList<String>();
	int n=sc.nextInt();
	for(int i=0;i<n;i++){
	 passengers.add(sc.next());
	}
    System.out.println("LIst elements");
	for(int i=0;i<n;i++){
        System.out.println(passengers.get(i));
    }
    System.out.println("name");
    String newpass=sc.next();
    System.out.println("add name at 0 Index");
    passengers.add(0,newpass);
    System.out.println("Add name at last index");
    passengers.add(newpass);
    System.out.println("check name present:");
    passengers.contains(newpass);
    System.out.println(passengers.get(0));
    System.out.println(passengers.get(n-1));
    System.out.println(passengers.size());
    for(int i=0;i<n;i++){
    System.out.println(passengers.get(i));
	}
} 
    
}