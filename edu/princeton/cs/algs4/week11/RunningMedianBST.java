import java.util.Locale;
import java.util.Scanner;

public class RunningMedianBST {

    static class Node {
        long key;
        int count;
        int size;
        Node left;
        Node right;

        Node(long key) {
            this.key = key;
            this.count = 1;
            this.size = 1;
        }
    }

    static int size(Node n) {
        return n == null ? 0 : n.size;
    }

    static Node insert(Node root, long key) {
        if (root == null) return new Node(key);
        Node cur = root;
        while (true) {
            cur.size++;
            if (key == cur.key) {
                cur.count++;
                return root;
            }
            if (key < cur.key) {
                if (cur.left == null) {
                    cur.left = new Node(key);
                    return root;
                }
                cur = cur.left;
            } else {
                if (cur.right == null) {
                    cur.right = new Node(key);
                    return root;
                }
                cur = cur.right;
            }
        }
    }

    static long select(Node root, int k) {
        Node cur = root;
        while (cur != null) {
            int leftSize = size(cur.left);
            if (k <= leftSize) {
                cur = cur.left;
            } else if (k <= leftSize + cur.count) {
                return cur.key;
            } else {
                k -= leftSize + cur.count;
                cur = cur.right;
            }
        }
        throw new IllegalArgumentException("k out of range");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node root = null;
        StringBuilder out = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            root = insert(root, sc.nextLong());
            double median;
            if (i % 2 == 1) {
                median = select(root, i / 2 + 1);
            } else {
                median = (select(root, i / 2) + select(root, i / 2 + 1)) / 2.0;
            }
            out.append(String.format(Locale.US, "%.1f", median)).append('\n');
        }
        System.out.print(out);
    }
}
