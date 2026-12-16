import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class SurveyElementarySorts {

    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int v = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > v) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = v;
        }
    }

    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[min]) min = j;
            }
            int t = a[i];
            a[i] = a[min];
            a[min] = t;
        }
    }

    static int[] readFile(String path) throws IOException {
        List<Integer> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                for (String tok : line.split("\\s+")) {
                    list.add(Integer.parseInt(tok));
                }
            }
        }
        int[] a = new int[list.size()];
        for (int i = 0; i < a.length; i++) a[i] = list.get(i);
        return a;
    }

    static void report(String name, int[] base, int reps) {
        double insertion = 0;
        double selection = 0;
        for (int r = 0; r < reps; r++) {
            int[] a = base.clone();
            long t0 = System.nanoTime();
            insertionSort(a);
            insertion += (System.nanoTime() - t0) / 1_000_000.0;

            a = base.clone();
            t0 = System.nanoTime();
            selectionSort(a);
            selection += (System.nanoTime() - t0) / 1_000_000.0;
        }
        System.out.printf(Locale.US, "%-14s %8d %14.3f %14.3f%n",
                name, base.length, insertion / reps, selection / reps);
    }

    public static void main(String[] args) throws IOException {
        int[] sizes = {1000, 5000, 10000, 20000};
        System.out.printf(Locale.US, "%-14s %8s %14s %14s%n", "Data", "N", "Insertion(ms)", "Selection(ms)");

        if (args.length > 0) {
            int[] fileData = readFile(args[0]);
            int total = fileData.length;
            boolean truncated = total > 20000;
            if (truncated) fileData = Arrays.copyOf(fileData, 20000);
            report("file", fileData, 3);
            if (truncated) {
                System.out.println("(file has " + total + " values, measured the first 20000 only)");
            }
        }

        Random rnd = new Random(42);
        for (int n : sizes) {
            int[] random = new int[n];
            for (int i = 0; i < n; i++) random[i] = rnd.nextInt(1_000_000);

            int[] ascending = new int[n];
            for (int i = 0; i < n; i++) ascending[i] = i;

            int[] descending = new int[n];
            for (int i = 0; i < n; i++) descending[i] = n - i;

            int[] equal = new int[n];
            Arrays.fill(equal, 7);

            report("random", random, 5);
            report("ascending", ascending, 3);
            report("descending", descending, 3);
            report("equal", equal, 3);
        }
    }
}
