import java.util.Scanner;

public class TreeLCA {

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

    public static Node lca(Node root, int v1, int v2) {
        if (root == null) return null;
        if (v1 < root.data && v2 < root.data) {
            return lca(root.left, v1, v2);
        }
        if (v1 > root.data && v2 > root.data) {
            return lca(root.right, v1, v2);
        }
        return root;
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
            int v1 = sc.nextInt();
            int v2 = sc.nextInt();
            Node ans = lca(root, v1, v2);
            out.append(ans == null ? -1 : ans.data).append('\n');
        }
        System.out.print(out);
    }
}
