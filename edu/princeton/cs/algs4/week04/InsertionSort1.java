import java.util.Scanner;

public class InsertionSort1 {

    static void print(int[] a) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < a.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(a[i]);
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        int value = a[n - 1];
        int i = n - 2;
        while (i >= 0 && a[i] > value) {
            a[i + 1] = a[i];
            print(a);
            i--;
        }
        a[i + 1] = value;
        print(a);
    }
}
