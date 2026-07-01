package generics;

import java.util.ArrayList;
import java.util.List;

public class Basket<T extends Fruit> {
    List<T> fruits;

    public void add(T fruit) {
        fruits.add(fruit);
    }

    public float getWeight() {
        float result = 0;
        for (T fruits : fruits) {
            result += fruits.getWeight();
        }
        return result;
    }

    public static <T extends Fruit> void transfer(Basket<? extends T> src, Basket<? super T> dst) {
        dst.fruits.addAll(src.fruits);
        src.fruits.clear();
    }

    public int compare(Basket another) {
        return Float.compare(getWeight(), another.getWeight());
    }

    public Basket() {
        fruits = new ArrayList<>();
    }
}