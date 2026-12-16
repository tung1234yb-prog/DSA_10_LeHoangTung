import java.io.*;
import java.util.*;

public class DetectCycleDirected {
    public boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] color = new int[V];
        for (int s = 0; s < V; s++) {
            if (color[s] != 0) {
                continue;
            }
            ArrayDeque<int[]> stack = new ArrayDeque<>();
            color[s] = 1;
            stack.push(new int[]{s, 0});
            while (!stack.isEmpty()) {
                int[] frame = stack.peek();
                int v = frame[0];
                int i = frame[1];
                if (i < adj.get(v).size()) {
                    frame[1]++;
                    int w = adj.get(v).get(i);
                    if (color[w] == 1) {
                        return true;
                    }
                    if (color[w] == 0) {
                        color[w] = 1;
                        stack.push(new int[]{w, 0});
                    }
                } else {
                    color[v] = 2;
                    stack.pop();
                }
            }
        }
        return false;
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
        int V = in.nextInt();
        int E = in.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < E; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            adj.get(u).add(v);
        }
        System.out.println(new DetectCycleDirected().isCyclic(V, adj));
    }
}
