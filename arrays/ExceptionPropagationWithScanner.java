import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionPropagationWithScanner {

    public static void main(String[] args) {
        System.out.println("main() started");

        try (Scanner sc = new Scanner(System.in)) {
            int a = readInt(sc, "Enter first integer (a): ");
            int b = readInt(sc, "Enter second integer (b): ");

            // 1. add(): does not handle exception -> propagates to main()
            try {
                add(a, b);
            } catch (IllegalArgumentException e) {
                System.out.println("Caught in main() from add(): " + e.getMessage());
            }

            // 2. multiply(): handles exception locally -> does not propagate to main()
            multiply(a, b);

            // 3. divide(): handles exception locally AND throws to caller (main())
            try {
                divide(a, b);
            } catch (ArithmeticException e) {
                System.out.println("Caught in main() from divide(): " + e.getMessage());
            }
        }

        System.out.println("main() finished");
    }

    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a whole number.");
                sc.nextLine(); // clear the invalid token from the buffer
            }
        }
    }

    // Pattern 1: Don't handle exception -> let it propagate up the call stack
    static void add(int a, int b) {
        System.out.println("Inside add()");
        if (a < 0 || b < 0) {
            throw new IllegalArgumentException("Negative numbers are not allowed in add()");
        }
        System.out.println("Sum: " + (a + b));
    }

    // Pattern 2: Handle exception locally using try-catch
    static void multiply(int a, int b) {
        System.out.println("Inside multiply()");
        try {
            if (b == 0) {
                throw new ArithmeticException("Multiplying by zero warning");
            }
            System.out.println("Product: " + (a * b));
        } catch (ArithmeticException e) {
            System.out.println("Handled inside multiply(): " + e.getMessage());
        }
    }

    // Pattern 3: Handle exception locally AND also throw to caller
    static void divide(int a, int b) throws ArithmeticException {
        System.out.println("Inside divide()");
        try {
            int result = a / b; // throws ArithmeticException if b == 0
            System.out.println("Quotient: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Handled/logged inside divide(), now throwing to caller...");
            throw e; // rethrow to caller
        }
    }
}