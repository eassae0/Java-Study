package concurrency;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.*;

public class NotMyRace {

    private final static ExecutorService tunnel = Executors.newFixedThreadPool(3);
    private final static CountDownLatch prepared = new CountDownLatch(10);
    private final static CountDownLatch finished = new CountDownLatch(10);
    private final static Map<Integer, Long> time = new ConcurrentHashMap<>();
    private static int numberFirst = -1;
    private final static Object monitorForWinner = new Object();

    public static void main(String[] args) {

        for (int i = 0; i < 10; i++) {
            final int number = i;
            new Thread(new Runnable() {
                @Override
                public void run() {
                    long start = System.currentTimeMillis();
                    long timeForPreparing = (long) (Math.random() * 5000 + 2000);;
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
                    try {
                        Thread.sleep(timeRoadFirst);
                        System.out.println(number + " finish first road");
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }


                    long timeTunnel = (long) (Math.random() * 1000 + 1000);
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
                    System.out.println(number + " start second road");
                    try {
                        Thread.sleep(timeRoadSecond);
                        synchronized (monitorForWinner) {
                            if (numberFirst == -1) {
                                numberFirst = number;
                            }
                        }
                        long finish = System.currentTimeMillis();
                        System.out.println(number + " finish second road");
                        time.put(number, finish - start);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    finished.countDown();
                }
            }).start();
        }

        try {
            finished.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        tunnel.shutdown();


        System.out.println("Winner " + numberFirst + " : " + time.get(numberFirst));
        System.out.println("Table racers: ");
        for (Integer number : time.keySet()) {
            System.out.println(number + ". " + time.get(number));
        };
    }
}