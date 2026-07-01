package oop.multithreading;

import java.util.Random;

public class Main {

    static int guessNumber;
    static int i = 0;
    static int bound = 1_000_000_000;
    static boolean isGuessed = false;

    public static void main(String[] args) {
        Random random = new Random();
        int hiddenNumber = random.nextInt(bound);

        Thread timer = new Thread(new Runnable() {
            @Override
            public void run() {
                while (!isGuessed) {
                    System.out.println(i);
                    i++;
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException ignored) {
                    }
                }
            }
        });
        timer.start();
        Thread guesser = new Thread(new Runnable() {
            @Override
            public void run() {
                while (guessNumber != hiddenNumber) {
                    guessNumber = random.nextInt(bound);
                    System.out.println(guessNumber);
                }
                isGuessed = true;
                System.out.println("Число угадано: " + hiddenNumber);
            }
        });
        guesser.start();


    }
}
