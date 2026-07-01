package collections;

import java.util.Objects;

public class Car {
    private String brand;
    private int number;

    public Car(String brand, int number) {
        this.brand = brand;
        this.number = number;
    }

    public String getBrand() {
        return brand;
    }

    public int getNumber() {
        return number;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Car) {
            Car car = (Car) obj;
            return Objects.equals(car.brand, this.brand) && car.number == this.number;
        } return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, number);
    }
}
