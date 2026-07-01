package oop.inheritance;

public class Triangle extends Shape{

    private int c;

    public Triangle(int a) {
        this(a, a, a);
    }
    public Triangle(int a, int b, int c) {
        super(a, b);
        this.c = c;

    }

    public double perimeter() {
        return getA() + getB() + c;
    }
}
