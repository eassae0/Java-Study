package oop.examples;

public class Main {
    public static void main(String[] args) {

        Person p1 = new Person("Oleg", 5);
        Person p2 = new Person("Oleg", 6);

        System.out.println(p1.getName() == "Oleg");
    }
}
