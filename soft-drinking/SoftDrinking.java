
import java.util.*;

public class SoftDrinking {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            int n = Integer.parseInt(parts[0]);
            int k = Integer.parseInt(parts[1]);
            int l = Integer.parseInt(parts[2]);
            int c = Integer.parseInt(parts[3]);
            int d = Integer.parseInt(parts[4]);
            int p = Integer.parseInt(parts[5]);
            int nl = Integer.parseInt(parts[6]);
            int np = Integer.parseInt(parts[7]);
            int totalMilliliters  = (k * l) / nl; // (kl) / (nl)
            int totalLime = c * d; // c * d
            int totalSalt = p / np; // p / np
            System.out.println(Math.min(totalMilliliters, Math.min(totalLime, totalSalt)) / n);
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }
    }
}
