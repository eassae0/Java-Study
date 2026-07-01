package oop.inheritance;

public final class Rectangle extends Shape{

    public Rectangle(int a, int b) {
        super(a, b);
    }

    @Override
    public double perimeter() {
        return (getA() + getB()) * 2;
    }

}
