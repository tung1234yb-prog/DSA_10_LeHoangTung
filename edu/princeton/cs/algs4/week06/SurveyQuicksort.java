import java.util.Locale;
import java.util.Random;

public class SurveyQuicksort {

    private static final int MAX_PLAIN = 20000;
    private static final int MAX_INSERTION = 20000;
    private static final int[] SIZES = {1000, 2000, 5000, 10000, 20000, 50000, 100000};

    private static final int QUICK_FULL = 0;
    private static final int QUICK_PLAIN = 1;
    private static final int MERGE = 2;
    private static final int INSERTION = 3;

    private static final double NOT_RUN = -1.0;
    private static final double OVERFLOW = -2.0;

    public static void main(String[] args) {
        System.out.println("Times in milliseconds (average of repeated runs)");
        System.out.println("QuickSort without shuffle and InsertionSort limited to N <= " + MAX_PLAIN);
        System.out.println("overflow = StackOverflowError, n/a = not run at this size");
        System.out.println();
        printHeader();

        Random rnd = new Random(20240515L);
        String[] types = {"random", "ascending", "descending", "equal"};
        for (String type : types) {
            int reps = type.equals("random") ? 5 : 3;
            for (int n : SIZES) {
                int[] data = generate(type, n, rnd);
                double quickFull = measure(data, QUICK_FULL, reps, rnd);
                double quickPlain = n <= MAX_PLAIN ? measure(data, QUICK_PLAIN, reps, rnd) : NOT_RUN;
                double merge = measure(data, MERGE, reps, rnd);
                double insertion = n <= MAX_INSERTION ? measure(data, INSERTION, reps, rnd) : NOT_RUN;
                printRow(type, n, quickFull, quickPlain, merge, insertion);
            }
        }
    }

    private static void printHeader() {
        System.out.printf("%-12s %8s %14s %14s %12s %12s%n",
                "Data", "N", "Quick(shuffle)", "Quick(plain)", "Merge", "Insertion");
    }

    private static void printRow(String label, int n, double qf, double qp, double m, double ins) {
        System.out.printf("%-12s %8d %14s %14s %12s %12s%n",
                label, n, fmt(qf), fmt(qp), fmt(m), fmt(ins));
    }

    private static String fmt(double ms) {
        if (ms == OVERFLOW) return "overflow";
        if (ms < 0) return "n/a";
        return String.format(Locale.US, "%.3f", ms);
    }

    private static int[] generate(String type, int n, Random rnd) {
        int[] a = new int[n];
        if (type.equals("random")) {
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(10 * n + 1);
        } else if (type.equals("ascending")) {
            for (int i = 0; i < n; i++) a[i] = i;
        } else if (type.equals("descending")) {
            for (int i = 0; i < n; i++) a[i] = n - i;
        } else {
            for (int i = 0; i < n; i++) a[i] = 42;
        }
        return a;
    }

    private static double measure(int[] src, int algo, int reps, Random rnd) {
        double total = 0.0;
        int used = 0;
        for (int r = 0; r < reps; r++) {
            int[] a = src.clone();
            long t0 = System.nanoTime();
            try {
                switch (algo) {
                    case QUICK_FULL:
                        quickSort(a, true, rnd);
                        break;
                    case QUICK_PLAIN:
                        quickSort(a, false, rnd);
                        break;
                    case MERGE:
                        mergeSort(a);
                        break;
                    case INSERTION:
                        insertionSort(a);
                        break;
                    default:
                        break;
                }
            } catch (StackOverflowError e) {
                return OVERFLOW;
            }
            long elapsed = System.nanoTime() - t0;
            total += elapsed;
            used++;
            if (elapsed > 2000000000L) break;
        }
        if (used == 0) return NOT_RUN;
        return total / used / 1000000.0;
    }

    private static void quickSort(int[] a, boolean doShuffle, Random rnd) {
        if (doShuffle) shuffle(a, rnd);
        quickSort(a, 0, a.length - 1);
    }

    private static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(a, lo, hi);
        quickSort(a, lo, p - 1);
        quickSort(a, p + 1, hi);
    }

    private static int partition(int[] a, int lo, int hi) {
        int pivot = a[lo];
        int i = lo;
        int j = hi + 1;
        while (true) {
            while (a[++i] < pivot) {
                if (i == hi) break;
            }
            while (pivot < a[--j]) {
                if (j == lo) break;
            }
            if (i >= j) break;
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
        int t = a[lo];
        a[lo] = a[j];
        a[j] = t;
        return j;
    }

    private static void shuffle(int[] a, Random rnd) {
        for (int i = a.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            int t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
    }

    private static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    private static void mergeSort(int[] a) {
        int[] aux = new int[a.length];
        mergeSort(a, aux, 0, a.length - 1);
    }

    private static void mergeSort(int[] a, int[] aux, int lo, int hi) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;
        mergeSort(a, aux, lo, mid);
        mergeSort(a, aux, mid + 1, hi);
        merge(a, aux, lo, mid, hi);
    }

    private static void merge(int[] a, int[] aux, int lo, int mid, int hi) {
        for (int k = lo; k <= hi; k++) aux[k] = a[k];
        int i = lo;
        int j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) a[k] = aux[j++];
            else if (j > hi) a[k] = aux[i++];
            else if (aux[j] < aux[i]) a[k] = aux[j++];
            else a[k] = aux[i++];
        }
    }
}
