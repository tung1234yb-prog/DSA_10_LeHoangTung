import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class IntroTutorialChallenges {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = nextNonEmpty(br);
        if (line == null) return;
        int v = Integer.parseInt(line.trim());
        line = nextNonEmpty(br);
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
        System.out.println(binarySearch(a, idx, v));
    }

    private static int binarySearch(int[] a, int n, int key) {
        int lo = 0;
        int hi = n - 1;
        int ans = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == key) {
                ans = mid;
                hi = mid - 1;
            } else if (a[mid] < key) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }

    private static String nextNonEmpty(BufferedReader br) throws IOException {
        String l;
        while ((l = br.readLine()) != null) {
            if (!l.trim().isEmpty()) return l;
        }
        return null;
    }
}
