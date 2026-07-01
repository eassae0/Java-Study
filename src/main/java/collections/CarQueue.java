package collections;

public interface CarQueue<T> extends CarCollections<T> {
    boolean add(T car);
    T peek();
    T pool();
}
