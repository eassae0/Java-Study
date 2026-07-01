package collections;

import java.util.*;

public class CarHashMap<K, V> implements CarMap<K, V> {

    private final static int INITIAL_CAPACITY = 16;
    private final static double LOAD_FACTOR = 0.75;
    private Object[] array = new Object[INITIAL_CAPACITY];
    private int size = 0;

    @Override
    public void put(K key, V value) {
        if (size >= array.length * LOAD_FACTOR) increaseArray();

        if (put(key, value, array)) size++;
    }

    private boolean put(K key, V value, Object[] dst) {
        int index = getElementPosition(key, dst.length);
        Entry existedElement = (Entry) dst[index];
        if (existedElement == null) {
            dst[index] = new Entry(key, value, null);
            return true;
        } else {
            while (true) {
                if (existedElement.key.equals(key)) {
                    existedElement.value = value;
                    return false;
                }
                if (existedElement.next == null) {
                    existedElement.next = new Entry(key, value, null);
                    return true;
                }
                existedElement = existedElement.next;
            }
        }
    }

    @Override
    public V get(K key) {
        int index = getElementPosition(key, array.length);
        Entry existedElement = (Entry) array[index];
        while (existedElement != null) {
            if (existedElement.key.equals(key)) {
                return existedElement.value;
            }
            existedElement = existedElement.next;
        }
        return null;
    }

    @Override
    public Set<K> keySet() {
        Set<K> carOwners = new HashSet<>();
        for (Object entry : array) {
            Entry existedElement = (Entry) entry;
            while (existedElement != null) {
                carOwners.add(existedElement.key);
                existedElement = existedElement.next;
            }
        }
        return carOwners;
    }

    @Override
    public List<V> values() {
        List<V> cars = new ArrayList<>();
        for (Object entry : array) {
            Entry existedElement = (Entry) entry;
            while (existedElement != null) {
                cars.add(existedElement.value);
                existedElement = existedElement.next;
            }
        }
        return cars;
    }

    @Override
    public boolean remove(K key) {
        int index = getElementPosition(key, array.length);
        if (array[index] == null) return false;

        Entry secondLast = (Entry) array[index];
        Entry last = secondLast.next;

        if (secondLast.key.equals(key)) {
            array[index] = last;
            size--;
            return true;
        }
        while (last != null) {
            if (last.key.equals(key)) {
                secondLast.next = last.next;
                size--;
                return true;
            } else {
                secondLast = last;
                last = last.next;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        array = new Object[INITIAL_CAPACITY];
        size = 0;
    }

    private void increaseArray() {
        Object[] newArray = new Object[array.length * 2];
        for (Object entry : array) {
            Entry existedElement = (Entry) entry;
            while (existedElement != null) {
                put(existedElement.key, existedElement.value,  newArray);
                existedElement = existedElement.next;
            }
        }
    array = newArray;
    }

    private int getElementPosition(K key, int length) {
        return Math.abs(key.hashCode() % length);
    }


    private class Entry {
        private K key;
        private V value;
        private Entry next;

        public Entry(K key, V value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
