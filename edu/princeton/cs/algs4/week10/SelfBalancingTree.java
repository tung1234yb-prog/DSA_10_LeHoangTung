import java.util.Scanner;

public class SelfBalancingTree {

    static class Node {
        int val;
        int height;
        int size;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
            this.height = 0;
            this.size = 1;
        }
    }

    static int h(Node n) {
        return n == null ? -1 : n.height;
    }

    static int sz(Node n) {
        return n == null ? 0 : n.size;
    }

    static void update(Node n) {
        n.height = 1 + Math.max(h(n.left), h(n.right));
        n.size = 1 + sz(n.left) + sz(n.right);
    }

    static int balance(Node n) {
        return n == null ? 0 : h(n.left) - h(n.right);
    }

    static Node rotateRight(Node y) {
        Node x = y.left;
        y.left = x.right;
        x.right = y;
        update(y);
        update(x);
        return x;
    }

    static Node rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        update(x);
        update(y);
        return y;
    }

    public static Node insert(Node root, int val) {
        if (root == null) return new Node(val);
        if (val < root.val) {
            root.left = insert(root.left, val);
        } else if (val > root.val) {
            root.right = insert(root.right, val);
        } else {
            return root;
        }
        update(root);
        int b = balance(root);
        if (b > 1 && val < root.left.val) {
            return rotateRight(root);
        }
        if (b < -1 && val > root.right.val) {
            return rotateLeft(root);
        }
        if (b > 1 && val > root.left.val) {
            root.left = rotateLeft(root.left);
            return rotateRight(root);
        }
        if (b < -1 && val < root.right.val) {
            root.right = rotateRight(root.right);
            return rotateLeft(root);
        }
        return root;
    }

    static void inOrder(Node n, StringBuilder sb) {
        if (n == null) return;
        inOrder(n.left, sb);
        if (sb.length() > 0) sb.append(' ');
        sb.append(n.val);
        inOrder(n.right, sb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            int n = sc.nextInt();
            Node root = null;
            for (int i = 0; i < n; i++) {
                root = insert(root, sc.nextInt());
                StringBuilder line = new StringBuilder();
                inOrder(root, line);
                out.append(line).append('\n');
            }
        }
        System.out.print(out);
    }
}
