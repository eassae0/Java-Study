package generics;

import java.util.List;

public class Box<T extends Number & Comparable<T>> {
    private T[] array;

    public T[] getArray() {
        return array;
    }

    public void setArray(T[] array) {
        this.array = array;
    }

    public double avg() {
        double res = 0;
        for (T element : array) {
            res += ((Number) element).doubleValue();
        }
        return res / array.length;
    }

    public static <U> void transfer(List<U> src, List<U> dst) {
        dst.addAll(src);
        src.clear();
    }

    public int compare(Box<?> another) {
        if (avg() > another.avg()) return 1;
        if (avg() < another.avg()) return -1;
        return 0;
    }

    public Box(T... array) {
        this.array = array;
    }
}
