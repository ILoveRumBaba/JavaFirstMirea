package ru.mirea.Блок_практик_5.task23;

import java.util.Arrays;
import java.util.Objects;

public class ArrayQueueModule {
    private static Object[] elements = new Object[8];
    private static int head;
    private static int size;

    public static void enqueue(Object element) {
        Objects.requireNonNull(element);
        ensureCapacity(size + 1);
        elements[(head + size) % elements.length] = element;
        size++;
    }

    public static Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }

    public static Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    public static void clear() {
        Arrays.fill(elements, null);
        head = 0;
        size = 0;
    }

    private static void ensureCapacity(int capacity) {
        if (capacity <= elements.length) {
            return;
        }
        Object[] next = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            next[i] = elements[(head + i) % elements.length];
        }
        elements = next;
        head = 0;
    }
}
