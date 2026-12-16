import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class JavaStringReverse {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) {
            System.out.println("No");
            return;
        }
        s = s.trim();
        int i = 0;
        int j = s.length() - 1;
        boolean ok = true;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                ok = false;
                break;
            }
            i++;
            j--;
        }
        System.out.println(ok ? "Yes" : "No");
    }
}
