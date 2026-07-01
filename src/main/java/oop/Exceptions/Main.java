package oop.Exceptions;

public class Main {
    public static void main(String[] args) {

        int[] array = new int[10];
        try {
            for (int i = 0; i < 11; i++) {
                array[i] = i;
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getClass());
        }
    }
}
