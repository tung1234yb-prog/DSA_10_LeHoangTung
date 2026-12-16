import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class IsBinarySearchTree {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node build(int[] a) {
        if (a.length == 0 || a[0] == 0) return null;
        Node root = new Node(a[0]);
        Queue<Node> q = new ArrayDeque<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < a.length) {
            Node cur = q.poll();
            if (i < a.length) {
                if (a[i] != 0) {
                    cur.left = new Node(a[i]);
                    q.add(cur.left);
                }
                i++;
            }
            if (i < a.length) {
                if (a[i] != 0) {
                    cur.right = new Node(a[i]);
                    q.add(cur.right);
                }
                i++;
            }
        }
        return root;
    }

    public static boolean checkBST(Node root) {
        return check(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    static boolean check(Node x, long lo, long hi) {
        if (x == null) return true;
        if (x.data <= lo || x.data >= hi) return false;
        return check(x.left, lo, x.data) && check(x.right, x.data, hi);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Node root = build(a);
            out.append(checkBST(root) ? "Yes" : "No").append('\n');
        }
        System.out.print(out);
    }
}
