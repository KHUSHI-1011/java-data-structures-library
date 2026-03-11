package array;

/**
 * A dynamic array that grows automatically when full.
 * No use of Java's built-in ArrayList or other collections.
 */
public class DynamicArray {
    private int[] data;
    private int size;
    private static final int INITIAL_CAPACITY = 10;

    public DynamicArray() {
        this(INITIAL_CAPACITY);
    }

    public DynamicArray(int initialCapacity) {
        data = new int[Math.max(1, initialCapacity)];
        size = 0;
    }

    /** Adds an element at the end. Resizes if necessary. */
    public void add(int element) {
        ensureCapacity(size + 1);
        data[size++] = element;
    }

    /** Removes element at index. Shifts subsequent elements left. */
    public int remove(int index) {
        checkIndex(index);
        int removed = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        return removed;
    }

    /** Returns element at index. */
    public int get(int index) {
        checkIndex(index);
        return data[index];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    /** Doubles capacity when needed. */
    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= data.length) return;
        int newCapacity = Math.max(data.length * 2, minCapacity);
        int[] newData = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    /** Returns a copy of the internal array up to size (for algorithms that need int[]). */
    public int[] toArray() {
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = data[i];
        }
        return result;
    }
}
