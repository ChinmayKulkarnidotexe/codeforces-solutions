import java.util.*;

public class BeautifulMatrix {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int currRow = 0, currCol = 0;
            for (int i = 0; i < 5; i++) {
                String[] parts = sc.nextLine().split(" ");
                for (int k = 0; k < 5; k++) {
                    if (parts[k].equals("1")) {
                        currRow = i;
                        currCol = k;
                        break;
                    }
                }
            }   System.out.println(Math.abs(2 - currRow) + Math.abs(2 - currCol));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}