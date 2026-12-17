package ru.mirea.Блок_практик_7.task31;

import java.util.ArrayList;
import java.util.List;

public class Tree23 {
    static class Node {
        boolean leaf;
        Proc data;
        int key;
        int minKey;
        int k1;
        int k2;
        Node[] ch = new Node[3];
        int cnt;

        Node(Proc data) {
            this.leaf = true;
            this.data = data;
            this.key = data.key;
            this.minKey = data.key;
        }

        Node() {
            this.leaf = false;
        }

        String label() {
            if (leaf) {
                return String.valueOf(key);
            }
            if (cnt == 2) {
                return k1 + "-";
            }
            return k1 + " " + k2;
        }
    }

    private Node root;

    public boolean contains(int key) {
        Node cur = root;
        while (cur != null) {
            if (cur.leaf) {
                return cur.key == key;
            }
            cur = pickChild(cur, key);
        }
        return false;
    }

    private Node pickChild(Node n, int key) {
        if (key < n.k1) {
            return n.ch[0];
        }
        if (n.cnt == 2 || key < n.k2) {
            return n.ch[1];
        }
        return n.ch[2];
    }

    private int pickIndex(Node n, int key) {
        if (key < n.k1) {
            return 0;
        }
        if (n.cnt == 2 || key < n.k2) {
            return 1;
        }
        return 2;
    }

    private void update(Node n) {
        if (n.leaf) {
            n.minKey = n.key;
            return;
        }
        n.minKey = n.ch[0].minKey;
        n.k1 = n.cnt >= 2 ? n.ch[1].minKey : 0;
        n.k2 = n.cnt >= 3 ? n.ch[2].minKey : 0;
    }

    private Node makeInternal(Node a, Node b) {
        Node n = new Node();
        n.ch[0] = a;
        n.ch[1] = b;
        n.cnt = 2;
        update(n);
        return n;
    }

    public boolean insert(Proc proc) {
        if (contains(proc.key)) {
            return false;
        }
        Node leaf = new Node(proc);
        if (root == null) {
            root = leaf;
            return true;
        }
        if (root.leaf) {
            root = leaf.key < root.key ? makeInternal(leaf, root) : makeInternal(root, leaf);
            return true;
        }
        Node split = insertRec(root, leaf);
        if (split != null) {
            root = makeInternal(root, split);
        }
        return true;
    }

    private Node insertRec(Node n, Node leaf) {
        if (n.ch[0].leaf) {
            Node[] tmp = new Node[n.cnt + 1];
            int i = 0;
            while (i < n.cnt && n.ch[i].minKey < leaf.minKey) {
                tmp[i] = n.ch[i];
                i++;
            }
            tmp[i] = leaf;
            while (i < n.cnt) {
                tmp[i + 1] = n.ch[i];
                i++;
            }
            return applyInsert(n, tmp);
        }
        int idx = pickIndex(n, leaf.key);
        Node split = insertRec(n.ch[idx], leaf);
        if (split == null) {
            update(n);
            return null;
        }
        Node[] tmp = new Node[n.cnt + 1];
        for (int i = 0, j = 0; i < n.cnt; i++) {
            tmp[j++] = n.ch[i];
            if (i == idx) {
                tmp[j++] = split;
            }
        }
        return applyInsert(n, tmp);
    }

    private Node applyInsert(Node n, Node[] tmp) {
        if (tmp.length <= 3) {
            for (int i = 0; i < tmp.length; i++) {
                n.ch[i] = tmp[i];
            }
            n.cnt = tmp.length;
            update(n);
            return null;
        }
        n.ch[0] = tmp[0];
        n.ch[1] = tmp[1];
        n.ch[2] = null;
        n.cnt = 2;
        update(n);
        return makeInternal(tmp[2], tmp[3]);
    }

    public boolean delete(int key) {
        if (root == null || !contains(key)) {
            return false;
        }
        if (root.leaf) {
            root = null;
            return true;
        }
        deleteRec(root, key);
        if (!root.leaf && root.cnt == 1) {
            root = root.ch[0];
        }
        return true;
    }

    private void deleteRec(Node n, int key) {
        if (n.ch[0].leaf) {
            int pos = 0;
            while (pos < n.cnt && n.ch[pos].key != key) {
                pos++;
            }
            removeAt(n, pos);
            if (n.cnt >= 1) {
                update(n);
            }
            return;
        }
        int idx = pickIndex(n, key);
        deleteRec(n.ch[idx], key);
        if (n.ch[idx].cnt == 1) {
            fixChild(n, idx);
        }
        update(n);
    }

    private void fixChild(Node p, int idx) {
        Node cur = p.ch[idx];
        if (idx > 0 && p.ch[idx - 1].cnt == 3) {
            Node left = p.ch[idx - 1];
            cur.ch[1] = cur.ch[0];
            cur.ch[0] = left.ch[2];
            cur.cnt = 2;
            left.ch[2] = null;
            left.cnt = 2;
            update(left);
            update(cur);
            return;
        }
        if (idx + 1 < p.cnt && p.ch[idx + 1].cnt == 3) {
            Node right = p.ch[idx + 1];
            cur.ch[1] = right.ch[0];
            cur.cnt = 2;
            right.ch[0] = right.ch[1];
            right.ch[1] = right.ch[2];
            right.ch[2] = null;
            right.cnt = 2;
            update(cur);
            update(right);
            return;
        }
        if (idx > 0) {
            Node left = p.ch[idx - 1];
            left.ch[2] = cur.ch[0];
            left.cnt = 3;
            update(left);
            removeAt(p, idx);
        } else {
            Node right = p.ch[1];
            right.ch[2] = right.ch[1];
            right.ch[1] = right.ch[0];
            right.ch[0] = cur.ch[0];
            right.cnt = 3;
            update(right);
            removeAt(p, 0);
        }
    }

    private void removeAt(Node p, int pos) {
        for (int i = pos; i < p.cnt - 1; i++) {
            p.ch[i] = p.ch[i + 1];
        }
        p.ch[p.cnt - 1] = null;
        p.cnt--;
    }

    public void printPost() {
        if (root == null) {
            System.out.println("Дерево пусто");
            return;
        }
        List<String> out = new ArrayList<>();
        collectPost(root, out);
        System.out.println(String.join(", ", out));
    }

    private void collectPost(Node n, List<String> out) {
        if (!n.leaf) {
            for (int i = 0; i < n.cnt; i++) {
                collectPost(n.ch[i], out);
            }
        }
        out.add(n.label());
    }

    public List<Proc> getRecords() {
        List<Proc> list = new ArrayList<>();
        if (root != null) {
            collectRecords(root, list);
        }
        return list;
    }

    private void collectRecords(Node n, List<Proc> list) {
        if (n.leaf) {
            list.add(n.data);
            return;
        }
        for (int i = 0; i < n.cnt; i++) {
            collectRecords(n.ch[i], list);
        }
    }
}