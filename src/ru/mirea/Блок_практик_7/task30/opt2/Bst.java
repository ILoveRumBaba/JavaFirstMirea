package ru.mirea.Блок_практик_7.task30.opt2;

import java.util.Stack;

public class Bst {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    private Node root;
    private int count;

    public int binSearch(int item) {
        Node cur = root;
        while (cur != null) {
            if (item == cur.data) {
                return 1;
            }
            cur = item > cur.data ? cur.right : cur.left;
        }
        return 0;
    }

    public int insert(int item) {
        if (root == null) {
            root = new Node(item);
            count++;
            return 1;
        }
        Node cur = root;
        while (true) {
            if (item == cur.data) {
                return 2;
            }
            if (item > cur.data) {
                if (cur.right == null) {
                    cur.right = new Node(item);
                    count++;
                    return 1;
                }
                cur = cur.right;
            } else {
                if (cur.left == null) {
                    cur.left = new Node(item);
                    count++;
                    return 1;
                }
                cur = cur.left;
            }
        }
    }

    public int delete(int item) {
        Node parent = null;
        Node z = root;
        while (z != null && z.data != item) {
            parent = z;
            z = item > z.data ? z.right : z.left;
        }
        if (z == null) {
            return 0;
        }
        Node repl;
        if (z.right == null) {
            repl = z.left;
        } else {
            Node y = z.right;
            if (y.left == null) {
                y.left = z.left;
                repl = y;
            } else {
                Node x = y.left;
                while (x.left != null) {
                    y = x;
                    x = x.left;
                }
                y.left = x.right;
                x.left = z.left;
                x.right = z.right;
                repl = x;
            }
        }
        if (parent == null) {
            root = repl;
        } else if (parent.left == z) {
            parent.left = repl;
        } else {
            parent.right = repl;
        }
        count--;
        return 1;
    }

    public void walk() {
        walk(root);
        System.out.println();
    }

    private void walk(Node node) {
        if (node == null) {
            return;
        }
        walk(node.left);
        System.out.print(node.data + " ");
        walk(node.right);
    }

    public void traverse() {
        Stack<Node> stack = new Stack<>();
        Node cur = root;
        while (true) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            if (stack.isEmpty()) {
                System.out.println();
                return;
            }
            cur = stack.pop();
            System.out.print(cur.data + " ");
            cur = cur.right;
        }
    }

    public void destroy() {
        destroy(root);
        root = null;
        count = 0;
    }

    private void destroy(Node node) {
        if (node == null) {
            return;
        }
        destroy(node.left);
        destroy(node.right);
        node.left = null;
        node.right = null;
    }

    public Node minimum() {
        if (root == null) {
            return null;
        }
        Node cur = root;
        while (cur.left != null) {
            cur = cur.left;
        }
        return cur;
    }

    public Node maximum() {
        if (root == null) {
            return null;
        }
        Node cur = root;
        while (cur.right != null) {
            cur = cur.right;
        }
        return cur;
    }

    public boolean isBst() {
        return isBstUtil(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isBstUtil(Node node, long min, long max) {
        if (node == null) {
            return true;
        }
        if (node.data <= min || node.data >= max) {
            return false;
        }
        return isBstUtil(node.left, min, node.data) && isBstUtil(node.right, node.data, max);
    }

    public int height() {
        return height(root);
    }

    private int height(Node node) {
        if (node == null) {
            return 0;
        }
        return Math.max(height(node.left), height(node.right)) + 1;
    }

    public int size() {
        return count;
    }

    public static void main(String[] args) {
        Bst tree = new Bst();
        int[] vals = {50, 30, 70, 20, 40, 60, 80, 10, 35, 65};
        for (int v : vals) {
            tree.insert(v);
        }

        System.out.print("Дерево (walk): ");
        tree.walk();
        System.out.print("Дерево (traverse): ");
        tree.traverse();
        System.out.println("Это BST: " + tree.isBst());
        System.out.println("Min: " + tree.minimum().data + ", Max: " + tree.maximum().data);

        tree.delete(30);
        System.out.print("После удаления 30: ");
        tree.walk();
        System.out.println("Поиск 30: " + tree.binSearch(30));

        tree.destroy();
        System.out.println("После удаления дерева, узлов: " + tree.size());

        Bst q1 = new Bst();
        for (int i = 1; i <= 64; i += 2) {
            q1.insert(i);
        }
        for (int i = 2; i <= 64; i += 2) {
            q1.insert(i);
        }
        System.out.println("Высота (вопрос 1): " + q1.height());

        Bst q2 = new Bst();
        q2.insert(32);
        q2.insert(16);
        q2.insert(48);
        for (int i = 1; i <= 64; i += 2) {
            q2.insert(i);
        }
        for (int i = 2; i <= 64; i += 2) {
            if (i != 16 && i != 32 && i != 48) {
                q2.insert(i);
            }
        }
        System.out.println("Высота (вопрос 2): " + q2.height());
    }
}