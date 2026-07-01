package oop.inheritance;

public abstract class Shape {
    protected int a, b;


    public Shape(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public abstract double perimeter();

    public final void showPerimeter() {
        System.out.println(perimeter());
    }

    public final int getA() {
        return a;
    }

    public final int getB() {
        return b;
    }
}
