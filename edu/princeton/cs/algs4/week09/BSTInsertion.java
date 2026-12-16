import java.util.Scanner;

public class BSTInsertion {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    static void preOrder(Node root, StringBuilder sb) {
        if (root == null) return;
        if (sb.length() > 0) sb.append(' ');
        sb.append(root.data);
        preOrder(root.left, sb);
        preOrder(root.right, sb);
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
            }
            StringBuilder line = new StringBuilder();
            preOrder(root, line);
            out.append(line).append('\n');
        }
        System.out.print(out);
    }
}
