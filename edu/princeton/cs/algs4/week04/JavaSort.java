import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class JavaSort {

    static class Student {
        int id;
        String name;
        double cgpa;

        Student(int id, String name, double cgpa) {
            this.id = id;
            this.name = name;
            this.cgpa = cgpa;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Student> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            double cgpa = Double.parseDouble(sc.next());
            list.add(new Student(id, name, cgpa));
        }

        list.sort(Comparator
                .comparingDouble((Student s) -> s.cgpa).reversed()
                .thenComparing((Student s) -> s.name)
                .thenComparingInt((Student s) -> s.id));

        StringBuilder sb = new StringBuilder();
        for (Student s : list) {
            sb.append(s.name).append(' ')
              .append(String.valueOf(s.cgpa)).append(' ')
              .append(s.id).append('\n');
        }
        System.out.print(sb);
    }
}
