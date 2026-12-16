import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class FindTheRunningMedian {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = nextNonEmpty(br);
        if (line == null) return;
        int n = Integer.parseInt(line.trim());
        PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> upper = new PriorityQueue<>();
        int read = 0;
        StringBuilder out = new StringBuilder();
        while (read < n) {
            String l = br.readLine();
            if (l == null) break;
            StringTokenizer st = new StringTokenizer(l);
            while (st.hasMoreTokens() && read < n) {
                int x = Integer.parseInt(st.nextToken());
                read++;
                add(lower, upper, x);
                double median;
                if (lower.size() > upper.size()) {
                    median = lower.peek();
                } else {
                    median = (lower.peek() + upper.peek()) / 2.0;
                }
                out.append(String.format(Locale.US, "%.1f", median)).append('\n');
            }
        }
        System.out.print(out.toString());
    }

    private static void add(PriorityQueue<Integer> lower, PriorityQueue<Integer> upper, int x) {
        if (lower.isEmpty() || x <= lower.peek()) {
            lower.add(x);
        } else {
            upper.add(x);
        }
        if (lower.size() > upper.size() + 1) {
            upper.add(lower.poll());
        } else if (upper.size() > lower.size()) {
            lower.add(upper.poll());
        }
    }

    private static String nextNonEmpty(BufferedReader br) throws IOException {
        String l;
        while ((l = br.readLine()) != null) {
            if (!l.trim().isEmpty()) return l;
        }
        return null;
    }
}
