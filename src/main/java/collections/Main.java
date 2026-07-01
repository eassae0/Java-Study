package collections;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Car> set = new HashSet<>();

        Car first = new Car("Brand", 1);
        Car second = new Car("Brand1", 1);

        set.add(first);
        set.add(second);

        first.setNumber(5);

        System.out.println(set.contains(new Car("Brand1", 1)));





    }
}
