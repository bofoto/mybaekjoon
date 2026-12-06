
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class _1193 {

    public static void main(String[] args) throws IOException {
        int n = 1;
        // int m = 1;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // System.out.println("X 입력");
        int X = Integer.parseInt(br.readLine());

        for (; X > n; n++) {
            X -= n;
            // System.out.println(X + "/" + n);
        }
        if (n % 2 == 0) {
            System.out.println(X + "/" + (n + 1 - X));
        } else {
            System.out.println((n + 1 - X) + "/" + X);
        }
    }

}
