import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AVLTree {

    private static class Node {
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

    private Node root;

    private int h(Node n) {
        return n == null ? -1 : n.height;
    }

    private int sz(Node n) {
        return n == null ? 0 : n.size;
    }

    private void update(Node n) {
        n.height = 1 + Math.max(h(n.left), h(n.right));
        n.size = 1 + sz(n.left) + sz(n.right);
    }

    private int balance(Node n) {
        return n == null ? 0 : h(n.left) - h(n.right);
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        y.left = x.right;
        x.right = y;
        update(y);
        update(x);
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        update(x);
        update(y);
        return y;
    }

    private Node rebalance(Node n) {
        update(n);
        int b = balance(n);
        if (b > 1) {
            if (balance(n.left) < 0) n.left = rotateLeft(n.left);
            return rotateRight(n);
        }
        if (b < -1) {
            if (balance(n.right) > 0) n.right = rotateRight(n.right);
            return rotateLeft(n);
        }
        return n;
    }

    public void insert(int val) {
        root = insert(root, val);
    }

    private Node insert(Node n, int val) {
        if (n == null) return new Node(val);
        if (val < n.val) {
            n.left = insert(n.left, val);
        } else if (val > n.val) {
            n.right = insert(n.right, val);
        } else {
            return n;
        }
        return rebalance(n);
    }

    public void delete(int val) {
        root = delete(root, val);
    }

    private Node delete(Node n, int val) {
        if (n == null) return null;
        if (val < n.val) {
            n.left = delete(n.left, val);
        } else if (val > n.val) {
            n.right = delete(n.right, val);
        } else {
            if (n.left == null || n.right == null) {
                n = (n.left != null) ? n.left : n.right;
                if (n == null) return null;
            } else {
                Node succ = n.right;
                while (succ.left != null) succ = succ.left;
                n.val = succ.val;
                n.right = delete(n.right, succ.val);
            }
        }
        return rebalance(n);
    }

    public boolean contains(int val) {
        Node n = root;
        while (n != null) {
            if (val < n.val) {
                n = n.left;
            } else if (val > n.val) {
                n = n.right;
            } else {
                return true;
            }
        }
        return false;
    }

    public int height() {
        return h(root);
    }

    public int size() {
        return sz(root);
    }

    public void inOrder(StringBuilder sb) {
        inOrder(root, sb);
    }

    private void inOrder(Node n, StringBuilder sb) {
        if (n == null) return;
        inOrder(n.left, sb);
        if (sb.length() > 0) sb.append(' ');
        sb.append(n.val);
        inOrder(n.right, sb);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        AVLTree tree = new AVLTree();
        StringBuilder out = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] p = line.split("\\s+");
            switch (p[0]) {
                case "insert":
                    tree.insert(Integer.parseInt(p[1]));
                    break;
                case "delete":
                    tree.delete(Integer.parseInt(p[1]));
                    break;
                case "contains":
                    out.append(tree.contains(Integer.parseInt(p[1])) ? "true" : "false").append('\n');
                    break;
                case "print": {
                    StringBuilder sb = new StringBuilder();
                    tree.inOrder(sb);
                    out.append(sb).append('\n');
                    break;
                }
                case "height":
                    out.append(tree.height()).append('\n');
                    break;
                case "size":
                    out.append(tree.size()).append('\n');
                    break;
                default:
                    break;
            }
        }
        System.out.print(out);
    }
}
