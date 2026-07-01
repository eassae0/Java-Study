package oop.IInterfaces;

public class Cook implements Worker, Driver {

    public void work() {
        System.out.println("Повар работает");
    }


    public void drive() {
        System.out.println("Повар водит машину");
    }
}
