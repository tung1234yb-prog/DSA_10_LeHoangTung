import java.io.*;
import java.util.*;

public class DetectCyclesIn2DGrid {
    public boolean containsCycle(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j]) {
                    continue;
                }
                ArrayDeque<int[]> stack = new ArrayDeque<>();
                stack.push(new int[]{i, j, i, j});
                visited[i][j] = true;
                while (!stack.isEmpty()) {
                    int[] cur = stack.pop();
                    for (int d = 0; d < 4; d++) {
                        int nr = cur[0] + dr[d];
                        int nc = cur[1] + dc[d];
                        if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                            continue;
                        }
                        if (grid[nr][nc] != grid[cur[0]][cur[1]]) {
                            continue;
                        }
                        if (nr == cur[2] && nc == cur[3]) {
                            continue;
                        }
                        if (visited[nr][nc]) {
                            return true;
                        }
                        visited[nr][nc] = true;
                        stack.push(new int[]{nr, nc, cur[0], cur[1]});
                    }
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
        int n = in.nextInt();
        int m = in.nextInt();
        char[][] grid = new char[n][];
        for (int i = 0; i < n; i++) {
            String row = in.next();
            grid[i] = row.toCharArray();
        }
        System.out.println(new DetectCyclesIn2DGrid().containsCycle(grid));
    }
}
