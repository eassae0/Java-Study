package concurrency;

import java.util.concurrent.*;

public class MyRace {
    public static void main(String[] args) {
        int numberOfRiders = 3;
        Semaphore tunnel = new Semaphore(3, true);
        CountDownLatch prepared = new CountDownLatch(numberOfRiders);
        CountDownLatch finished = new CountDownLatch(numberOfRiders);
        long[] time = new long[numberOfRiders];

        for (int i = 0; i < numberOfRiders; i++) {
            final int number = i;
            new Thread(() -> {
                long timeForPreparing = (long) (Math.random() * 5000 + 2000);
                time[number] = timeForPreparing;
                System.out.println(number + " start preparing");
                try {
                    Thread.sleep(timeForPreparing);
                    System.out.println(number + " finish preparing");
                    prepared.countDown();
                    prepared.await();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                long timeRoadFirst = (long) (Math.random() * 1000 + 1000);
                System.out.println(number + " start first road");
                long startTime = System.currentTimeMillis();

                try {
                    Thread.sleep(timeRoadFirst);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(number + " finish first road");


                long timeTunnel = (long) (Math.random() * 1000 + 1000);
                try {
                    tunnel.acquire();
                    try {
                        System.out.println(number + " start tunnel");
                        Thread.sleep(timeTunnel);
                        System.out.println(number + " finish tunnel");
                    } finally {
                        tunnel.release();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                long timeRoadSecond = (long) (Math.random() * 1000 + 1000);
                System.out.println(number + " start second road");
                try {
                    Thread.sleep(timeRoadSecond);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                time[number] += System.currentTimeMillis() - startTime;
                System.out.println(number + " finish second road");
                finished.countDown();
            }).start();
        }

        try {
            finished.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        int indexFirst = 0;
        for (int i = 1; i < numberOfRiders; i++) {
            if (time[i] < time[indexFirst]) {
                indexFirst = i;
            }
        }
        System.out.println("\nWINNER " + indexFirst + " : " + time[indexFirst]);
        System.out.println("\n=== TOTAL TABLE ===");
        for (int i = 0; i < numberOfRiders; i++) {
            System.out.println(i + ". " + time[i]);
        }
    }
}
