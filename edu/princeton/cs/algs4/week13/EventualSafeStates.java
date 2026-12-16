import java.io.*;
import java.util.*;

public class EventualSafeStates {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        List<Integer> result = new ArrayList<>();
        for (int v = 0; v < n; v++) {
            if (isSafe(v, graph, color)) {
                result.add(v);
            }
        }
        return result;
    }

    private boolean isSafe(int v, int[][] graph, int[] color) {
        if (color[v] != 0) {
            return color[v] == 2;
        }
        color[v] = 1;
        for (int w : graph[v]) {
            if (!isSafe(w, graph, color)) {
                return false;
            }
        }
        color[v] = 2;
        return true;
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
        int[][] graph = new int[n][];
        for (int i = 0; i < n; i++) {
            int k = in.nextInt();
            graph[i] = new int[k];
            for (int j = 0; j < k; j++) {
                graph[i][j] = in.nextInt();
            }
        }
        List<Integer> safe = new EventualSafeStates().eventualSafeNodes(graph);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < safe.size(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(safe.get(i));
        }
        System.out.println(sb);
    }
}
