package ru.mirea.Блок_практик_7.task30.opt2;

import java.util.PriorityQueue;

public class Huffman {
    static class Node implements Comparable<Node> {
        char ch;
        int freq;
        Node left;
        Node right;

        Node(char ch, int freq, Node left, Node right) {
            this.ch = ch;
            this.freq = freq;
            this.left = left;
            this.right = right;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.freq, other.freq);
        }
    }

    static Node build(char[] chars, int[] freqs) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (int i = 0; i < chars.length; i++) {
            pq.add(new Node(chars[i], freqs[i], null, null));
        }
        while (pq.size() > 1) {
            Node a = pq.poll();
            Node b = pq.poll();
            pq.add(new Node('\0', a.freq + b.freq, a, b));
        }
        return pq.poll();
    }

    static void printCodes(Node node, String code) {
        if (node == null) {
            return;
        }
        if (node.isLeaf()) {
            System.out.println(node.ch + " -> " + (code.isEmpty() ? "0" : code));
            return;
        }
        printCodes(node.left, code + "0");
        printCodes(node.right, code + "1");
    }

    public static void main(String[] args) {
        char[] chars = {'a', 'b', 'c', 'd', 'e'};
        int[] freqs = {12, 40, 15, 8, 25};
        Node root = build(chars, freqs);
        printCodes(root, "");
    }
}
