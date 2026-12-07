package ru.mirea.Блок_практик_5.task23;

import java.util.Arrays;
import java.util.Objects;

public class ArrayQueueADT {
    private Object[] elements = new Object[8];
    private int head;
    private int size;

    public static void enqueue(ArrayQueueADT queue, Object element) {
        Objects.requireNonNull(queue);
        Objects.requireNonNull(element);
        ensureCapacity(queue, queue.size + 1);
        queue.elements[(queue.head + queue.size) % queue.elements.length] = element;
        queue.size++;
    }

    public static Object element(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        if (isEmpty(queue)) {
            throw new IllegalStateException("Очередь пуста");
        }
        return queue.elements[queue.head];
    }

    public static Object dequeue(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        if (isEmpty(queue)) {
            throw new IllegalStateException("Очередь пуста");
        }
        Object result = queue.elements[queue.head];
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return result;
    }

    public static int size(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        return queue.size;
    }

    public static boolean isEmpty(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        return queue.size == 0;
    }

    public static void clear(ArrayQueueADT queue) {
        Objects.requireNonNull(queue);
        Arrays.fill(queue.elements, null);
        queue.head = 0;
        queue.size = 0;
    }

    private static void ensureCapacity(ArrayQueueADT queue, int capacity) {
        if (capacity <= queue.elements.length) {
            return;
        }
        Object[] next = new Object[queue.elements.length * 2];
        for (int i = 0; i < queue.size; i++) {
            next[i] = queue.elements[(queue.head + i) % queue.elements.length];
        }
        queue.elements = next;
        queue.head = 0;
    }
}
