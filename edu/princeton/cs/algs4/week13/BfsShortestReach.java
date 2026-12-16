import java.io.*;
import java.util.*;

public class BfsShortestReach {
    static int[] findShortestReach(ArrayList<ArrayList<Integer>> graph, int start) {
        int n = graph.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        dist[start] = 0;
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int w : graph.get(v)) {
                if (dist[w] == -1) {
                    dist[w] = dist[v] + 6;
                    queue.add(w);
                }
            }
        }
        return dist;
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
        StringBuilder out = new StringBuilder();
        int q = in.nextInt();
        for (int t = 0; t < q; t++) {
            int n = in.nextInt();
            int m = in.nextInt();
            ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                graph.add(new ArrayList<>());
            }
            for (int i = 0; i < m; i++) {
                int u = in.nextInt() - 1;
                int v = in.nextInt() - 1;
                graph.get(u).add(v);
                graph.get(v).add(u);
            }
            int s = in.nextInt() - 1;
            int[] dist = findShortestReach(graph, s);
            StringBuilder line = new StringBuilder();
            boolean first = true;
            for (int v = 0; v < n; v++) {
                if (v == s) {
                    continue;
                }
                if (!first) {
                    line.append(' ');
                }
                line.append(dist[v]);
                first = false;
            }
            out.append(line).append('\n');
        }
        System.out.print(out);
    }
}
