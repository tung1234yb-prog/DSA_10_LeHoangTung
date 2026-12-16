import java.io.*;
import java.util.*;

public class DijkstraShortestReach2 {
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
            List<List<int[]>> adj = new ArrayList<>(n + 1);
            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }
            for (int i = 0; i < m; i++) {
                int u = in.nextInt();
                int v = in.nextInt();
                int w = in.nextInt();
                adj.get(u).add(new int[]{v, w});
                adj.get(v).add(new int[]{u, w});
            }
            int s = in.nextInt();

            long inf = Long.MAX_VALUE / 4;
            long[] dist = new long[n + 1];
            boolean[] done = new boolean[n + 1];
            Arrays.fill(dist, inf);
            dist[s] = 0;
            PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
            pq.add(new long[]{0, s});
            while (!pq.isEmpty()) {
                long[] cur = pq.poll();
                int v = (int) cur[1];
                if (done[v]) {
                    continue;
                }
                done[v] = true;
                for (int[] e : adj.get(v)) {
                    int to = e[0];
                    long nd = dist[v] + e[1];
                    if (nd < dist[to]) {
                        dist[to] = nd;
                        pq.add(new long[]{nd, to});
                    }
                }
            }

            StringBuilder line = new StringBuilder();
            boolean first = true;
            for (int v = 1; v <= n; v++) {
                if (v == s) {
                    continue;
                }
                if (!first) {
                    line.append(' ');
                }
                line.append(dist[v] == inf ? -1 : dist[v]);
                first = false;
            }
            out.append(line).append('\n');
        }
        System.out.print(out);
    }
}
