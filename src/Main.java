public class Main {
    public static void main(String[] args) {
        NumberGenerator gen1 = new NumberGenerator();
        NumberGenerator gen2 = new NumberGenerator();

        Thread thread1 = new Thread(gen1);
        Thread thread2 = new Thread(gen2);

        thread1.setName("Thread-MAX");
        thread2.setName("Thread-MIN");

        thread1.setPriority(Thread.MAX_PRIORITY);
        thread2.setPriority(Thread.MIN_PRIORITY);

        thread1.start();
        thread2.start();
    }
}