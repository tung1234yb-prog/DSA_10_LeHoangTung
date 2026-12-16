import java.io.*;
import java.util.*;

public class LongestCycleInAGraph {
    public int longestCycle(int[] edges) {
        int n = edges.length;
        int[] state = new int[n];
        int[] position = new int[n];
        int best = -1;
        for (int start = 0; start < n; start++) {
            if (state[start] != 0) {
                continue;
            }
            ArrayList<Integer> path = new ArrayList<>();
            int cur = start;
            while (cur != -1 && state[cur] == 0) {
                state[cur] = 1;
                position[cur] = path.size();
                path.add(cur);
                cur = edges[cur];
            }
            if (cur != -1 && state[cur] == 1) {
                best = Math.max(best, path.size() - position[cur]);
            }
            for (int v : path) {
                state[v] = 2;
            }
        }
        return best;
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
        int[] edges = new int[n];
        for (int i = 0; i < n; i++) {
            edges[i] = in.nextInt();
        }
        System.out.println(new LongestCycleInAGraph().longestCycle(edges));
    }
}
