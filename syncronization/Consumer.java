package syncronization;

public class Consumer extends Thread {
    private Restaurant r;

    public Consumer(Restaurant r) {
        this.r = r;
    }

    @Override
    public void run() {
        while (true) {
            r.get();
        }
    }
}
