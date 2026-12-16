import java.io.*;
import java.util.*;

public class CourseSchedule {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] p : prerequisites) {
            int course = p[0];
            int pre = p[1];
            adj.get(pre).add(course);
            indegree[course]++;
        }
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        int taken = 0;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            taken++;
            for (int w : adj.get(v)) {
                indegree[w]--;
                if (indegree[w] == 0) {
                    queue.add(w);
                }
            }
        }
        return taken == numCourses;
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
        int numCourses = in.nextInt();
        int p = in.nextInt();
        int[][] prerequisites = new int[p][2];
        for (int i = 0; i < p; i++) {
            prerequisites[i][0] = in.nextInt();
            prerequisites[i][1] = in.nextInt();
        }
        System.out.println(new CourseSchedule().canFinish(numCourses, prerequisites));
    }
}
