import java.io.*;
import java.util.*;

public class ValidateBinaryTreeNodes {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int[] parent = new int[n];
        int[] indegree = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < n; i++) {
            int[] children = {leftChild[i], rightChild[i]};
            for (int c : children) {
                if (c == -1) {
                    continue;
                }
                indegree[c]++;
                if (indegree[c] > 1) {
                    return false;
                }
                int ra = find(parent, i);
                int rb = find(parent, c);
                if (ra == rb) {
                    return false;
                }
                parent[ra] = rb;
            }
        }
        int roots = 0;
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                roots++;
            }
        }
        if (roots != 1) {
            return false;
        }
        int root = find(parent, 0);
        for (int i = 1; i < n; i++) {
            if (find(parent, i) != root) {
                return false;
            }
        }
        return true;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    static class In {
        private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer tk;

        String next() throws IOException {
            while (tk == null || !tk.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) {
                    return null;
                }
                tk = new StringTokenizer(line);
            }
            return tk.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
    }

    public static void main(String[] args) throws IOException {
        In in = new In();
        int n = in.nextInt();
        int[] leftChild = new int[n];
        int[] rightChild = new int[n];
        for (int i = 0; i < n; i++) {
            leftChild[i] = in.nextInt();
        }
        for (int i = 0; i < n; i++) {
            rightChild[i] = in.nextInt();
        }
        System.out.println(new ValidateBinaryTreeNodes().validateBinaryTreeNodes(n, leftChild, rightChild));
    }
}
