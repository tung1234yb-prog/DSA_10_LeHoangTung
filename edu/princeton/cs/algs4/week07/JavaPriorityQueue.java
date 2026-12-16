import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class JavaPriorityQueue {

    static class Student {
        private final int id;
        private final String name;
        private final double cgpa;

        Student(int id, String name, double cgpa) {
            this.id = id;
            this.name = name;
            this.cgpa = cgpa;
        }

        int getId() {
            return id;
        }

        String getName() {
            return name;
        }

        double getCgpa() {
            return cgpa;
        }
    }

    static class StudentComparator implements Comparator<Student> {
        @Override
        public int compare(Student a, Student b) {
            int c = Double.compare(b.getCgpa(), a.getCgpa());
            if (c != 0) return c;
            c = a.getName().compareTo(b.getName());
            if (c != 0) return c;
            return Integer.compare(a.getId(), b.getId());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = nextNonEmpty(br);
        if (line == null) return;
        int n = Integer.parseInt(line.trim());
        PriorityQueue<Student> pq = new PriorityQueue<>(new StudentComparator());
        for (int i = 0; i < n; i++) {
            String l = br.readLine();
            if (l == null) break;
            l = l.trim();
            if (l.isEmpty()) {
                i--;
                continue;
            }
            StringTokenizer st = new StringTokenizer(l);
            String cmd = st.nextToken();
            if (cmd.equals("ENTER")) {
                String name = st.nextToken();
                double cgpa = Double.parseDouble(st.nextToken());
                int id = Integer.parseInt(st.nextToken());
                pq.add(new Student(id, name, cgpa));
            } else if (cmd.equals("SERVED")) {
                pq.poll();
            }
        }
        if (pq.isEmpty()) {
            System.out.println("EMPTY");
            return;
        }
        List<String> out = new ArrayList<>();
        while (!pq.isEmpty()) {
            Student s = pq.poll();
            out.add(s.getName());
        }
        StringBuilder sb = new StringBuilder();
        for (String s : out) {
            sb.append(s).append('\n');
        }
        System.out.print(sb.toString());
    }

    private static String nextNonEmpty(BufferedReader br) throws IOException {
        String l;
        while ((l = br.readLine()) != null) {
            if (!l.trim().isEmpty()) return l;
        }
        return null;
    }
}
