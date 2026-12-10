
import java.util.Scanner;

public class replacespace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        StringBuffer sb = new StringBuffer(str);

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == ' ') {
                sb.setCharAt(i, '-');
            }
        }

        System.out.println("Result: " + sb);
     sc.close();
    }
}
