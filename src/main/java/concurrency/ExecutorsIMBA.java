package concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorsIMBA {
    public static void main(String[] args) {
        CountDownLatch countDownLatch = new CountDownLatch(3);
        ExecutorService executorService = Executors.newFixedThreadPool(1);

        Runnable task1 = new Runnable() {
            @Override
            public void run() {
                int sum = 0;
                for (int i = 0; i < 1_000_000; i++) {
                    if (i % 2 == 0) sum += i;
                }
                System.out.println("1. " + sum);
                countDownLatch.countDown();
            }
        };
        Runnable task2 = new Runnable() {
            @Override
            public void run() {
                long sum = 0;
                for (int i = 0; i < 1_000_000; i++) {
                    if (i % 7 == 0) sum += (long) i;
                }
                System.out.println("2. " + sum);
                countDownLatch.countDown();
            }
        };
        Runnable task3 = new Runnable() {
            final Random random = new Random();

            @Override
            public void run() {
                int count = 0;
                List<Integer> arr = new ArrayList<>(1000);
                for (int i = 0; i < 1_000; i++) {
                    arr.add(random.nextInt(1001));
                }
                for (int i : arr) {
                    if (i % 2 == 0) count++;
                }
                System.out.println("3. " + count);
                countDownLatch.countDown();

            }
        };

        long start = System.currentTimeMillis();
        executorService.execute(task1);
        executorService.execute(task2);
        executorService.execute(task3);
        executorService.shutdown();
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        long finish = System.currentTimeMillis();
        System.out.println("All threads are terminated.");
        System.out.println("Время выполнения : " + (finish - start));
    }
}