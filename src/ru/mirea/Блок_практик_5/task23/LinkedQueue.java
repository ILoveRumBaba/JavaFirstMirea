package ru.mirea.Блок_практик_5.task23;

public class LinkedQueue extends AbstractQueue {
    private Node head;
    private Node tail;

    private static class Node {
        private final Object value;
        private Node next;

        private Node(Object value) {
            this.value = value;
        }
    }

    @Override
    protected void enqueueImpl(Object element) {
        Node node = new Node(element);
        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
    }

    @Override
    protected Object elementImpl() {
        return head.value;
    }

    @Override
    protected Object dequeueImpl() {
        Object result = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        return result;
    }

    @Override
    protected void clearImpl() {
        head = null;
        tail = null;
    }
}
