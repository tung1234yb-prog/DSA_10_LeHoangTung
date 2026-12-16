import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class JesseAndCookies {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = nextNonEmpty(br);
        if (line == null) return;
        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());
        PriorityQueue<Long> pq = new PriorityQueue<>();
        int read = 0;
        while (read < n) {
            String l = br.readLine();
            if (l == null) break;
            StringTokenizer t = new StringTokenizer(l);
            while (t.hasMoreTokens() && read < n) {
                pq.add(Long.parseLong(t.nextToken()));
                read++;
            }
        }
        int ops = 0;
        while (!pq.isEmpty() && pq.peek() < k) {
            if (pq.size() < 2) {
                ops = -1;
                break;
            }
            long m1 = pq.poll();
            long m2 = pq.poll();
            pq.add(m1 + 2 * m2);
            ops++;
        }
        if (!pq.isEmpty() && pq.peek() < k) ops = -1;
        System.out.println(ops);
    }

    private static String nextNonEmpty(BufferedReader br) throws IOException {
        String l;
        while ((l = br.readLine()) != null) {
            if (!l.trim().isEmpty()) return l;
        }
        return null;
    }
}
