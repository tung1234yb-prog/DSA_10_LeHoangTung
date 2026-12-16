import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeSet;

public class MissingNumbers {

    static int[] way1Hash(int[] a, int[] b) {
        Map<Integer, Integer> countA = new HashMap<>();
        for (int x : a) countA.merge(x, 1, Integer::sum);
        Map<Integer, Integer> countB = new HashMap<>();
        for (int x : b) countB.merge(x, 1, Integer::sum);
        TreeSet<Integer> res = new TreeSet<>();
        for (Map.Entry<Integer, Integer> e : countB.entrySet()) {
            if (e.getValue() > countA.getOrDefault(e.getKey(), 0)) {
                res.add(e.getKey());
            }
        }
        int[] out = new int[res.size()];
        int i = 0;
        for (int v : res) out[i++] = v;
        return out;
    }

    static int[] way2Sort(int[] a, int[] b) {
        int[] x = a.clone();
        int[] y = b.clone();
        Arrays.sort(x);
        Arrays.sort(y);
        List<Integer> res = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (j < y.length) {
            int v = y[j];
            int cb = 0;
            while (j < y.length && y[j] == v) {
                cb++;
                j++;
            }
            while (i < x.length && x[i] < v) i++;
            int ca = 0;
            while (i < x.length && x[i] == v) {
                ca++;
                i++;
            }
            if (cb > ca) res.add(v);
        }
        int[] out = new int[res.size()];
        for (int t = 0; t < out.length; t++) out[t] = res.get(t);
        return out;
    }

    static int[] way3Counting(int[] a, int[] b) {
        if (a.length == 0 && b.length == 0) return new int[0];
        int lo = Integer.MAX_VALUE;
        int hi = Integer.MIN_VALUE;
        for (int x : a) {
            if (x < lo) lo = x;
            if (x > hi) hi = x;
        }
        for (int x : b) {
            if (x < lo) lo = x;
            if (x > hi) hi = x;
        }
        int[] countA = new int[hi - lo + 1];
        int[] countB = new int[hi - lo + 1];
        for (int x : a) countA[x - lo]++;
        for (int x : b) countB[x - lo]++;
        int missing = 0;
        for (int i = 0; i < countA.length; i++) {
            if (countB[i] > countA[i]) missing++;
        }
        int[] out = new int[missing];
        int j = 0;
        for (int i = 0; i < countA.length; i++) {
            if (countB[i] > countA[i]) out[j++] = i + lo;
        }
        return out;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int m = sc.nextInt();
        int[] b = new int[m];
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();

        String mode = args.length > 0 ? args[0] : "1";
        int[] res;
        if (mode.equals("2")) {
            res = way2Sort(a, b);
        } else if (mode.equals("3")) {
            res = way3Counting(a, b);
        } else {
            res = way1Hash(a, b);
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < res.length; i++) {
            if (i > 0) out.append(' ');
            out.append(res[i]);
        }
        System.out.println(out);
    }
}
