package oop.IInterfaces;

public class Programmer implements Worker, Driver {
    public void work() {
        System.out.println("Программист работает");
    }

    public void drive() {
        System.out.println("Программист водит машину");
    }
}
