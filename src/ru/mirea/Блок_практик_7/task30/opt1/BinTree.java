package ru.mirea.Блок_практик_7.task30.opt1;

public class BinTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static int height(Node p) {
        if (p == null) {
            return 0;
        }
        return Math.max(height(p.left), height(p.right)) + 1;
    }

    static void reverse(Node p) {
        if (p == null) {
            return;
        }
        Node tmp = p.left;
        p.left = p.right;
        p.right = tmp;
        reverse(p.left);
        reverse(p.right);
    }

    static boolean lookup(Node node, int target) {
        if (node == null) {
            return false;
        }
        if (target == node.data) {
            return true;
        }
        if (target < node.data) {
            return lookup(node.left, target);
        }
        return lookup(node.right, target);
    }

    static int getWidth(Node root, int level) {
        if (root == null) {
            return 0;
        }
        if (level == 1) {
            return 1;
        }
        return getWidth(root.left, level - 1) + getWidth(root.right, level - 1);
    }

    static int getMaxWidth(Node root) {
        int maxW = 0;
        int h = height(root);
        for (int i = 1; i <= h; i++) {
            int w = getWidth(root, i);
            if (w > maxW) {
                maxW = w;
            }
        }
        return maxW;
    }

    static int size(Node node) {
        if (node == null) {
            return 0;
        }
        return size(node.left) + 1 + size(node.right);
    }

    static boolean sameTree(Node a, Node b) {
        if (a == null && b == null) {
            return true;
        }
        if (a != null && b != null) {
            return a.data == b.data && sameTree(a.left, b.left) && sameTree(a.right, b.right);
        }
        return false;
    }

    static Node sampleTree() {
        Node root = new Node(4);
        root.left = new Node(2);
        root.right = new Node(6);
        root.left.left = new Node(1);
        root.left.right = new Node(3);
        root.right.left = new Node(5);
        root.right.right = new Node(7);
        return root;
    }

    public static void main(String[] args) {
        Node root = sampleTree();
        Node copy = sampleTree();

        System.out.println("Высота: " + height(root));
        System.out.println("Размер: " + size(root));
        System.out.println("Ширина: " + getMaxWidth(root));
        System.out.println("Поиск 5: " + lookup(root, 5));
        System.out.println("Поиск 9: " + lookup(root, 9));
        System.out.println("Совпадают до отражения: " + sameTree(root, copy));

        reverse(root);
        System.out.println("Совпадают после отражения: " + sameTree(root, copy));
    }
}
