import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class SurveyMergesort {

    private static final int MAX_SLOW = 20000;
    private static final int[] SIZES = {1000, 2000, 5000, 10000, 20000, 50000, 100000};

    private static final int INSERTION = 0;
    private static final int SELECTION = 1;
    private static final int MERGE = 2;

    public static void main(String[] args) throws IOException {
        System.out.println("Times in milliseconds (average of repeated runs)");
        System.out.println("Insertion/Selection limited to N <= " + MAX_SLOW);
        System.out.println();
        printHeader();

        Random rnd = new Random(20240501L);
        String[] types = {"random", "ascending", "descending", "equal"};
        for (String type : types) {
            int reps = type.equals("random") ? 5 : 3;
            for (int n : SIZES) {
                int[] data = generate(type, n, rnd);
                double ins = n <= MAX_SLOW ? measure(data, INSERTION, reps) : -1.0;
                double sel = n <= MAX_SLOW ? measure(data, SELECTION, reps) : -1.0;
                double mer = measure(data, MERGE, reps);
                printRow(type, n, ins, sel, mer);
            }
        }

        if (args.length > 0) {
            try {
                runFile(args[0]);
            } catch (IOException e) {
                System.out.println("Cannot read file: " + args[0]);
            }
        }
    }

    private static void runFile(String path) throws IOException {
        int[] data = readInts(path);
        System.out.println();
        System.out.println("Input file: " + path + " (n = " + data.length + ")");
        System.out.println();
        printHeader();
        int reps = 3;
        double ins = data.length <= MAX_SLOW ? measure(data, INSERTION, reps) : -1.0;
        double sel = data.length <= MAX_SLOW ? measure(data, SELECTION, reps) : -1.0;
        double mer = measure(data, MERGE, reps);
        printRow("file", data.length, ins, sel, mer);
    }

    private static int[] readInts(String path) throws IOException {
        List<Integer> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.trim().split("[\\s,;]+");
                for (String p : parts) {
                    if (p.isEmpty()) continue;
                    list.add(Integer.parseInt(p));
                }
            }
        }
        int[] a = new int[list.size()];
        for (int i = 0; i < a.length; i++) {
            a[i] = list.get(i);
        }
        return a;
    }

    private static void printHeader() {
        System.out.printf("%-12s %8s %12s %12s %12s%n", "Data", "N", "Insertion", "Selection", "Merge");
    }

    private static void printRow(String label, int n, double ins, double sel, double mer) {
        System.out.printf("%-12s %8d %12s %12s %12s%n",
                label, n, fmt(ins), fmt(sel), fmt(mer));
    }

    private static String fmt(double ms) {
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

    private static double measure(int[] src, int algo, int reps) {
        double total = 0.0;
        for (int r = 0; r < reps; r++) {
            int[] a = src.clone();
            long t0 = System.nanoTime();
            switch (algo) {
                case INSERTION:
                    insertionSort(a);
                    break;
                case SELECTION:
                    selectionSort(a);
                    break;
                case MERGE:
                    mergeSort(a);
                    break;
                default:
                    break;
            }
            total += System.nanoTime() - t0;
        }
        return total / reps / 1000000.0;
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

    private static void selectionSort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[min]) min = j;
            }
            if (min != i) {
                int t = a[i];
                a[i] = a[min];
                a[min] = t;
            }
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
