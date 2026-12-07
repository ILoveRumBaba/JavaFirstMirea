package ru.mirea.Блок_практик_5.task22;

public class MyStack<T> {
    private final Object[] arr;
    private int top;
    private final int cap;

    public MyStack(int cap) {
        if (cap <= 0) {
            throw new IllegalArgumentException("Емкость стека должна быть больше нуля");
        }
        this.cap = cap;
        this.arr = new Object[cap];
        this.top = -1;
    }

    public void push(T val) {
        if (val == null) {
            throw new IllegalArgumentException("Нельзя поместить null в стек");
        }
        if (isFull()) {
            throw new IllegalStateException("Переполнение стека");
        }
        arr[++top] = val;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        }
        T val = (T) arr[top];
        arr[top--] = null;
        return val;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить PEEK для пустого стека");
        }
        return (T) arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == cap - 1;
    }

    public int size() {
        return top + 1;
    }

    public int getTop() {
        return top;
    }

    public void clear() {
        while (!isEmpty()) {
            arr[top--] = null;
        }
    }
}
