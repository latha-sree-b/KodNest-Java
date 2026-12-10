import java.util.*;
public class trplacespaceinstring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter s String");
        String str=sc.nextLine();
        StringBuffer sb=new StringBuffer(str);
        sb.replace(0,str.length()," ","-");
        System.out.println(sb);
    }
    
}
