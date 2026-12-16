import java.util.Scanner;

public class CountingSort1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] count = new int[100];
        for (int i = 0; i < n; i++) {
            count[sc.nextInt()]++;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            if (i > 0) sb.append(' ');
            sb.append(count[i]);
        }
        System.out.println(sb);
    }
}
