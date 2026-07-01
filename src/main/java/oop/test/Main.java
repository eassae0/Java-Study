package oop.test;


import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random random = new Random();
        for (int i = 1; i <= 100; i++) {
            System.out.println(String.format("%d. На кубике выпало %s точек", i,  random.nextInt(1, 7)));
        }
    }
}
















