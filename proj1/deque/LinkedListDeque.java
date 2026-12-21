package  deque;

import java.util.Iterator;

public class LinkedListDeque<T> implements Deque<T> {
    private final TNode sentinel;
    private int size;
    public TNode first;

    public class TNode {
        public TNode prev;
        public T item;
        public TNode next;

        public TNode(TNode p, T i, TNode n) {
            prev = p;
            item = i;
            next = n;
        }
    }

    public LinkedListDeque() {
        sentinel = new TNode(null, null, null);
        sentinel.prev = sentinel;
        sentinel.next = sentinel;
        size = 0;
    }

    @Override
    public void addFirst(T item) {
        TNode f_node = new TNode(sentinel, item, sentinel.next);
        sentinel.next.prev = f_node;
        sentinel.next = f_node;
        size++;
    }

    @Override
    public void addLast(T item) {
        TNode l_node = new TNode(sentinel.prev, item, sentinel);
        sentinel.prev.next = l_node;
        sentinel.prev = l_node;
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
        TNode current = sentinel.next;
        while (current != sentinel) {
            System.out.print(current.item + " ");
            current = current.next;
        }
        System.out.println('\n');
    }

    @Override
    public T removeFirst() {
        if (size == 0) {
            return null;
        }
        T a = sentinel.next.item;
        sentinel.next = sentinel.next.next;
        sentinel.next.prev = sentinel;
        size--;
        return a;
    }

    @Override
    public T removeLast() {
        if (size == 0) {
            return null;
        }
        T a = sentinel.prev.item;
        sentinel.prev = sentinel.prev.prev;
        sentinel.prev.next = sentinel;
        size--;
        return a;
    }

    @Override
    public T get(int index) {
        if (index >= size || index < 0) {
            return null;
        }
        TNode current = sentinel.next;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.item;
    }

    public T getRecursive(int index) {
        if (index >= size || index < 0) {
            return null;
        }

        TNode current = sentinel.next;
        if (index == 0) {
            return current.item;
        }
        return getRecursive(index - 1);
    }

    public Iterator<T> iterator() {
        return null;
    }

    public boolean equals(Object o) {
        return false;
    }

}