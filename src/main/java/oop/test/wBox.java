package oop.test;

public class wBox extends Box{

    private double weight;

    public wBox() {
        weight = 10;
    }

    public wBox(double size, double weight) {
        super(size);
        this.weight = weight;
    }

    public wBox(Box another, double weight) {
        super(another);
        this.weight = weight;
    }

    public wBox(double length, double width, double height, double weight) {
        super(length, width, height);
        this.weight = weight;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Вес: " + weight);
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}
