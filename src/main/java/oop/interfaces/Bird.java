package oop.interfaces;

public class Bird extends Animal implements AbleToFly, AbleToRun{
    @Override
    public void eat() {
        System.out.println("Птичий корм");
    }

    public void fly() {
        System.out.println("Птица летит");
    }

    @Override
    public void run() {
        System.out.println("Птичка бежит");
    }
}
