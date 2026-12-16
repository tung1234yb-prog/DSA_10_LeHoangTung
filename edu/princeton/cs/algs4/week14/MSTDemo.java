import java.util.*;

public class MSTDemo {
    static final int N = 8;
    static final String[] NAME = {"A", "B", "C", "D", "E", "F", "G", "H"};
    static final int[][] EDGES = {
        {0, 1, 7}, {0, 2, 6}, {0, 3, 9}, {1, 2, 2}, {1, 4, 5},
        {1, 5, 10}, {2, 3, 12}, {2, 6, 1}, {3, 6, 14}, {3, 7, 20},
        {4, 5, 4}, {4, 7, 13}, {5, 6, 3}, {5, 7, 8}, {6, 7, 16}
    };

    static List<List<int[]>> buildGraph() {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : EDGES) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }
        return adj;
    }

    static void prim(List<List<int[]>> adj) {
        boolean[] inMST = new boolean[N];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.add(new int[]{0, 0, -1});
        List<String> lines = new ArrayList<>();
        int total = 0;
        int count = 0;
        while (!pq.isEmpty() && count < N) {
            int[] cur = pq.poll();
            int w = cur[0];
            int v = cur[1];
            int from = cur[2];
            if (inMST[v]) {
                continue;
            }
            inMST[v] = true;
            count++;
            if (from != -1) {
                total += w;
                lines.add(NAME[from] + " - " + NAME[v] + " (" + w + ")");
            }
            for (int[] e : adj.get(v)) {
                if (!inMST[e[0]]) {
                    pq.add(new int[]{e[1], e[0], v});
                }
            }
        }
        System.out.println("(a) MST theo Prim:");
        for (String line : lines) {
            System.out.println(line);
        }
        System.out.println("Tong trong so: " + total);
        System.out.println();
    }

    static void kruskal() {
        Integer[] idx = new Integer[EDGES.length];
        for (int i = 0; i < idx.length; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> Integer.compare(EDGES[a][2], EDGES[b][2]));
        int[] parent = new int[N];
        int[] size = new int[N];
        for (int i = 0; i < N; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        List<String> lines = new ArrayList<>();
        int total = 0;
        for (int k : idx) {
            int u = EDGES[k][0];
            int v = EDGES[k][1];
            int w = EDGES[k][2];
            int ru = find(parent, u);
            int rv = find(parent, v);
            if (ru == rv) {
                continue;
            }
            if (size[ru] < size[rv]) {
                int tmp = ru;
                ru = rv;
                rv = tmp;
            }
            parent[rv] = ru;
            size[ru] += size[rv];
            total += w;
            lines.add(NAME[u] + " - " + NAME[v] + " (" + w + ")");
        }
        System.out.println("(b) MST theo Kruskal:");
        for (String line : lines) {
            System.out.println(line);
        }
        System.out.println("Tong trong so: " + total);
        System.out.println();
    }

    static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    static void dijkstra(List<List<int[]>> adj) {
        long inf = Long.MAX_VALUE / 4;
        long[] dist = new long[N];
        int[] prev = new int[N];
        boolean[] done = new boolean[N];
        Arrays.fill(dist, inf);
        Arrays.fill(prev, -1);
        dist[0] = 0;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.add(new long[]{0, 0});
        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int v = (int) cur[1];
            if (done[v]) {
                continue;
            }
            done[v] = true;
            for (int[] e : adj.get(v)) {
                long nd = dist[v] + e[1];
                if (nd < dist[e[0]]) {
                    dist[e[0]] = nd;
                    prev[e[0]] = v;
                    pq.add(new long[]{nd, e[0]});
                }
            }
        }
        ArrayList<Integer> path = new ArrayList<>();
        for (int v = 7; v != -1; v = prev[v]) {
            path.add(v);
        }
        Collections.reverse(path);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) {
                sb.append(" -> ");
            }
            sb.append(NAME[path.get(i)]);
        }
        System.out.println("(c) Duong di ngan nhat A -> H (Dijkstra):");
        System.out.println(sb);
        System.out.println("Do dai: " + dist[7]);
    }

    public static void main(String[] args) {
        List<List<int[]>> adj = buildGraph();
        prim(adj);
        kruskal();
        dijkstra(adj);
    }
}
