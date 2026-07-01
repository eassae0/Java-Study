package concurrency;

import java.util.concurrent.*;

public class MyRace {
    public static void main(String[] args) {
        ExecutorService tunnel = Executors.newFixedThreadPool(3);
        CountDownLatch prepared = new CountDownLatch(10);
        CountDownLatch finished = new CountDownLatch(10);
        long[] time = new long[10];
        
        for (int i = 0; i < 10; i++) {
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
                time[number] += timeRoadFirst;
                System.out.println(number + " start first road");
                try {
                    Thread.sleep(timeRoadFirst);
                    System.out.println(number + " finish first road");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }


                long timeTunnel = (long) (Math.random() * 1000 + 1000);
                time[number] += timeTunnel;

                CountDownLatch countDownLatch = new CountDownLatch(1);
                tunnel.execute(new Runnable() {
                    @Override
                    public void run() {
                        System.out.println(number + " start tunnel");
                        try {
                            Thread.sleep(timeTunnel);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println(number + " finish tunnel");
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }


                long timeRoadSecond = (long) (Math.random() * 1000 + 1000);
                time[number] += timeRoadSecond;
                System.out.println(number + " start second road");
                try {
                    Thread.sleep(timeRoadSecond);
                    System.out.println(number + " finish second road");

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                finished.countDown();
            }).start();
        }

        try {
            finished.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        tunnel.shutdown();

        int indexFirst = 0;
        long timeFirst = time[indexFirst];
        for (int i = 1; i < 10; i++) {
            if (time[i] < timeFirst) {
                timeFirst = time[i];
                indexFirst = i;
            }
        }
        System.out.println("Winner " + indexFirst + " : " + timeFirst);
        System.out.println("Table racers: ");
        for (int i = 0; i < 10; i++) {
            System.out.println(i + ". " + time[i]);
        };
    }
}