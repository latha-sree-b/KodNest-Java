
class MyThread extends Thread {

    int choice;

    MyThread(int choice) {
        this.choice = choice;
    }

    public void run() {

        if (choice == 1) {

            // Number printing
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
            }

        } else {

            // Character printing
            for (char ch = 'A'; ch <= 'E'; ch++) {
                System.out.println(ch);
            }
        }
    }
}

public class Main {

    public static void main(String[] args) {

        MyThread t1 = new MyThread(1);
        MyThread t2 = new MyThread(2);

        t1.start();
        t2.start();
    }
}
