import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

public class MinPriorityQueue {

    private int[] heap;
    private int n;

    public MinPriorityQueue() {
        this(16);
    }

    public MinPriorityQueue(int capacity) {
        heap = new int[Math.max(1, capacity)];
    }

    public void insert(int x) {
        if (n == heap.length) grow();
        heap[n] = x;
        swim(n);
        n++;
    }

    public int deleteMin() {
        if (n == 0) throw new NoSuchElementException("priority queue is empty");
        int min = heap[0];
        n--;
        heap[0] = heap[n];
        if (n > 0) sink(0);
        return min;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public int size() {
        return n;
    }

    private void swim(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap[parent] <= heap[i]) break;
            swap(parent, i);
            i = parent;
        }
    }

    private void sink(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int smallest = i;
            if (left < n && heap[left] < heap[smallest]) smallest = left;
            if (right < n && heap[right] < heap[smallest]) smallest = right;
            if (smallest == i) break;
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int i, int j) {
        int t = heap[i];
        heap[i] = heap[j];
        heap[j] = t;
    }

    private void grow() {
        int[] bigger = new int[heap.length * 2];
        System.arraycopy(heap, 0, bigger, 0, heap.length);
        heap = bigger;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = nextNonEmpty(br);
        if (line == null) return;
        int n = Integer.parseInt(line.trim());
        MinPriorityQueue pq = new MinPriorityQueue(Math.max(1, n));
        int read = 0;
        while (read < n) {
            String l = br.readLine();
            if (l == null) break;
            StringTokenizer st = new StringTokenizer(l);
            while (st.hasMoreTokens() && read < n) {
                pq.insert(Integer.parseInt(st.nextToken()));
                read++;
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(pq.deleteMin());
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
