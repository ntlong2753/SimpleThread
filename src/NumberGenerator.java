public class NumberGenerator implements Runnable{
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Số: " + i +
                        " | HashCode: " + this.hashCode() +
                        " | Thread: " + Thread.currentThread().getName());

                Thread.sleep(500);
            }
        }
        catch (InterruptedException e) {
            System.out.println("Thread bị ngắt quãng!");
        }
    }
}
