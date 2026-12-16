import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Pairs {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long k = sc.nextLong();
        Map<Long, Integer> count = new HashMap<>();
        for (int i = 0; i < n; i++) {
            long x = sc.nextLong();
            count.merge(x, 1, Integer::sum);
        }
        long pairs = 0;
        for (Map.Entry<Long, Integer> e : count.entrySet()) {
            long x = e.getKey();
            long c = e.getValue();
            if (k == 0) {
                pairs += c * (c - 1) / 2;
            } else if (count.containsKey(x + k)) {
                pairs += c * count.get(x + k);
            }
        }
        System.out.println(pairs);
    }
}
