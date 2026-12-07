package ru.mirea.Блок_практик_5.task23;

import java.util.Arrays;

public class ArrayQueue extends AbstractQueue {
    private Object[] elements = new Object[8];
    private int head;

    @Override
    protected void enqueueImpl(Object element) {
        ensureCapacity(size + 1);
        elements[(head + size) % elements.length] = element;
    }

    @Override
    protected Object elementImpl() {
        return elements[head];
    }

    @Override
    protected Object dequeueImpl() {
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        return result;
    }

    @Override
    protected void clearImpl() {
        Arrays.fill(elements, null);
        head = 0;
    }

    private void ensureCapacity(int capacity) {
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
