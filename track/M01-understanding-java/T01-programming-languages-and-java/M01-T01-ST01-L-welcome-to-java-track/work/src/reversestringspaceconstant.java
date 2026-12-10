import java.util.*;
public class reversestringspaceconstant {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str=sc.nextLine();
        StringBuilder sb=new StringBuilder();
        int n=str.length();
        for(int i=n-1;i>0;i--){
            sb.append(str.charAt(i));
            if(str)
        }
        for(int i=0;i<n;i++){
            if(str.charAt(i)==' '){
                sb.insert(i,' ');

            }
        }
        System.out.println(sb);
        sc.close();
    }
}
