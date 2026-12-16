import java.io.*;
import java.util.*;

public class PrimsMSTSpecialSubtree {
    static class Cost implements Comparable<Cost> {
        int r;
        int v;

        Cost(int r, int v) {
            this.r = r;
            this.v = v;
        }

        public int compareTo(Cost other) {
            return Integer.compare(this.r, other.r);
        }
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
        int m = in.nextInt();
        List<List<Cost>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            int w = in.nextInt();
            adj.get(u).add(new Cost(w, v));
            adj.get(v).add(new Cost(w, u));
        }
        int s = in.nextInt();

        boolean[] inMST = new boolean[n + 1];
        PriorityQueue<Cost> pq = new PriorityQueue<>();
        pq.add(new Cost(0, s));
        long total = 0;
        int count = 0;
        while (!pq.isEmpty() && count < n) {
            Cost cur = pq.poll();
            if (inMST[cur.v]) {
                continue;
            }
            inMST[cur.v] = true;
            total += cur.r;
            count++;
            for (Cost e : adj.get(cur.v)) {
                if (!inMST[e.v]) {
                    pq.add(new Cost(e.r, e.v));
                }
            }
        }
        System.out.println(total);
    }
}
