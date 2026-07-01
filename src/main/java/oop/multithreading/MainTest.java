package oop.multithreading;

public class MainTest {
    static int millisec = 0;
    static int count = 0;
    static volatile boolean isFinish = false;

    public static void main(String[] args) {

        Thread timer = new Thread(() -> {
            while (true) {
                if (millisec == 0) {
                    isFinish = true;
                    break;
                }
                millisec++;
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread counter = new Thread(() -> {
            while (!isFinish) {
                count++;
            }
            System.out.println("Счётчик: " + count);
        });
        counter.start();
        timer.start();

    }
}
