package collections;

public interface CarList<T> extends CarCollections<T> {
    T get(int index);

    boolean add(T car, int index);

    boolean add(T car);

    boolean removeAt(int index);

    boolean remove(T car);

    int size();

    void clear();
}
