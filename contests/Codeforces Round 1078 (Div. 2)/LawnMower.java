import java.util.*;
public class LawnMower {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine());
            // input
            for (int i = 0; i < t; i++) {
                String[] parts = sc.nextLine().split(" ");
                int n = Integer.parseInt(parts[0]);
                int w = Integer.parseInt(parts[1]);

                // process
                int result = 0;
                for (int k = 1; k <= n; ) {
                    if (k + w - 1 <= n) result += w - 1;
                    else result += n - k;
                    k += w;
                }
                // output
                if (n % w != 0 && result != 0) result++;
                System.out.println(result);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
