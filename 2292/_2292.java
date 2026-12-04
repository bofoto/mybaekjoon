import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class _2292 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int F = 1;                                            //Floor
        int L = 1;                                            //lastRoomNumber

        int N = Integer.parseInt(br.readLine());
        for ( ; N > L; ++F) {
            L += 6 * F;
        }

        System.out.println(F);
    }
}
