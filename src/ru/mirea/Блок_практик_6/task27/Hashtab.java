package ru.mirea.Блок_практик_6.task27;

public class Hashtab {
    private Node[] table;

    private static class Node {
        private final String key;
        private String value;
        private Node next;

        private Node(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    public void hashtabInit() {
        table = new Node[16];
    }

    public int hashtabHash(String key) {
        return Math.abs(key.hashCode()) % table.length;
    }

    public void hashtabAdd(String key, String value) {
        int idx = hashtabHash(key);
        Node cur = table[idx];
        while (cur != null) {
            if (cur.key.equals(key)) {
                cur.value = value;
                return;
            }
            cur = cur.next;
        }
        Node node = new Node(key, value);
        node.next = table[idx];
        table[idx] = node;
    }

    public String hashtabLookup(String key) {
        int idx = hashtabHash(key);
        Node cur = table[idx];
        while (cur != null) {
            if (cur.key.equals(key)) {
                return cur.value;
            }
            cur = cur.next;
        }
        return null;
    }

    public String hashtabDelete(String key) {
        int idx = hashtabHash(key);
        Node cur = table[idx];
        Node prev = null;
        while (cur != null) {
            if (cur.key.equals(key)) {
                if (prev == null) {
                    table[idx] = cur.next;
                } else {
                    prev.next = cur.next;
                }
                return cur.value;
            }
            prev = cur;
            cur = cur.next;
        }
        return null;
    }
}