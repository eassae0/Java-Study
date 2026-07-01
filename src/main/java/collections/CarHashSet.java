package collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public class CarHashSet<T> implements CarSet<T> {

    private Map<T, Object> map = new HashMap<>();
    private final Object object = new Object();


    @Override
    public boolean add(T car) {
        if (map.containsKey(car)) return false;
        map.put(car, object);
        return true;
    }

    @Override
    public boolean remove(T car) {
        return map.remove(car) != null;
    }

    @Override
    public boolean contains(T car) {
        return map.containsKey(car);
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public void clear() {
        map.clear();
    }


    @Override
    public Iterator<T> iterator() {
        return map.keySet().iterator();
    }
}

