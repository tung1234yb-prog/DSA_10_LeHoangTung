import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Quicksort1Partition {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = nextNonEmpty(br);
        if (line == null) return;
        int n = Integer.parseInt(line.trim());
        int[] a = new int[n];
        int idx = 0;
        while (idx < n) {
            String l = br.readLine();
            if (l == null) break;
            StringTokenizer st = new StringTokenizer(l);
            while (st.hasMoreTokens() && idx < n) {
                a[idx++] = Integer.parseInt(st.nextToken());
            }
        }
        n = idx;
        if (n == 0) {
            System.out.println();
            return;
        }
        int pivot = a[0];
        int[] left = new int[n];
        int[] right = new int[n];
        int lc = 0;
        int rc = 0;
        for (int i = 1; i < n; i++) {
            if (a[i] < pivot) left[lc++] = a[i];
            else right[rc++] = a[i];
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lc; i++) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(left[i]);
        }
        if (sb.length() > 0) sb.append(' ');
        sb.append(pivot);
        for (int i = 0; i < rc; i++) {
            sb.append(' ');
            sb.append(right[i]);
        }
        System.out.println(sb.toString());
    }

    private static String nextNonEmpty(BufferedReader br) throws IOException {
        String l;
        while ((l = br.readLine()) != null) {
            if (!l.trim().isEmpty()) return l;
        }
        return null;
    }
}
