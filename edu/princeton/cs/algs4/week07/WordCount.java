import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class WordCount {

    private static String[] keys = new String[64];
    private static int[] counts = new int[64];
    private static int distinct = 0;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder word = new StringBuilder();
        int c;
        while ((c = br.read()) != -1) {
            char ch = (char) c;
            if (Character.isLetterOrDigit(ch)) {
                word.append(Character.toLowerCase(ch));
            } else if (word.length() > 0) {
                add(word.toString());
                word.setLength(0);
            }
        }
        if (word.length() > 0) add(word.toString());

        String[] words = new String[distinct];
        int k = 0;
        for (String key : keys) {
            if (key != null) words[k++] = key;
        }
        Arrays.sort(words);

        StringBuilder out = new StringBuilder();
        for (String w : words) {
            out.append(w).append(' ').append(count(w)).append('\n');
        }
        System.out.print(out.toString());
    }

    private static int hash(String s) {
        return s.hashCode() & 0x7fffffff;
    }

    private static void add(String w) {
        if ((distinct + 1) * 2 >= keys.length) resize(keys.length * 2);
        int mask = keys.length - 1;
        int i = hash(w) & mask;
        while (keys[i] != null) {
            if (keys[i].equals(w)) {
                counts[i]++;
                return;
            }
            i = (i + 1) & mask;
        }
        keys[i] = w;
        counts[i] = 1;
        distinct++;
    }

    private static int count(String w) {
        int mask = keys.length - 1;
        int i = hash(w) & mask;
        while (keys[i] != null) {
            if (keys[i].equals(w)) return counts[i];
            i = (i + 1) & mask;
        }
        return 0;
    }

    private static void resize(int capacity) {
        String[] oldKeys = keys;
        int[] oldCounts = counts;
        keys = new String[capacity];
        counts = new int[capacity];
        int mask = capacity - 1;
        for (int old = 0; old < oldKeys.length; old++) {
            if (oldKeys[old] == null) continue;
            int i = hash(oldKeys[old]) & mask;
            while (keys[i] != null) i = (i + 1) & mask;
            keys[i] = oldKeys[old];
            counts[i] = oldCounts[old];
        }
    }
}
