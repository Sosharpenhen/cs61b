package deque;

import java.util.Iterator;

public class ArrayDeque<T> implements Deque<T> {
    private T[] items;
    private int size;
//    private int front;
//    private int back;

    public ArrayDeque() {
        items = (T[]) new Object[8];
        size = 0;
//        front = 0;
//        back = 0;
    }

    @Override
    public void addFirst(T item) {
        T[] a =  (T[]) new Object[size + 1];
        System.arraycopy(items, 0, a, 1, size);
        a[0] =  item;
        items = a;
        size++;
    }

    @Override
    public void addLast(T item) {
        if (size == items.length) {
            T[] a =  (T[]) new Object[size + 1];
            System.arraycopy(items, 0, a, 0, size);
            items = a;
        }

        items[size] = item;
        size++;
    }

//    @Override
//    public boolean isEmpty() {
//        return size == 0;
//    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void printDeque() {
        if (isEmpty()) {
            System.out.println();
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.print(items[i] + " ");
        }
        System.out.println();
    }

    @Override
    public T removeFirst() {
        if (size == 0) {
            return null;
        }
        T[] a =  (T[]) new Object[size - 1];
        T b = items[0];
        System.arraycopy(items, 1, a, 0, size-1);
        items = a;
        size--;
        return b;
    }

    @Override
    public T removeLast() {
        if (size == 0) {
            return null;
        }
        T[] a =  (T[]) new Object[size - 1];
        T b = items[size - 1];
        System.arraycopy(items, 0, a, 0, size-1);
        items = a;
        size--;
        return b;
    }

    @Override
    public T get(int index) {
        if (index >= size || index < 0) {
            return null;
        }
        return items[index];
    }

    public Iterator<T> iterator() {return null;}

    public boolean equals(Object o) {return false;}
}
