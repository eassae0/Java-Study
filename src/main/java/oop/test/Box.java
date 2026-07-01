package oop.test;

public class Box {
    protected double length;
    protected double width;
    protected double height;

     private double getVolume() {
        return length * width * height;
    }

    public void showInfo() {
        System.out.println(length + " * " + width +  " * " + height);
    }
     public void showVolume() {
        System.out.println(getVolume());
    }

     public Box(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

     public Box() {
        this(10, 10, 10);
    }

    public Box(double size) {
        this(size, size, size);
    }

    public Box(Box another) {
        this(another.length, another.width, another.height);
    }

     public int cmp(Box another) {
        if (getVolume() > another.getVolume()) {
            return 1;
        } else if (getVolume() < another.getVolume()) {
            return -1;
        } return 0;
    }

    public Box copy() {
        return new Box(length, width, height);
    }

    public Box increase() {
        return new Box(length*2, width*2, height*2);
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
}
