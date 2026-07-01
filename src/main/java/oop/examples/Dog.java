package oop.examples;

public class Dog {
    String name;
    String breed;
    double weight;

    int speed;

    String getInfo() {
        return "Имя: " + name + " Порода: " + breed + " Вес: " + weight;
    }

    void run() {
        for (int i = 0; i < speed; i++) {
            System.out.println(name + ": Бегу!");
        }
    }
}
