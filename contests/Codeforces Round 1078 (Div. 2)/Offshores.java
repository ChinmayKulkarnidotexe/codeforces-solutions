import java.util.*;
public class Offshores {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            //input
            int t = Integer.parseInt(sc.nextLine());
            for (int testCase = 0; testCase < t; testCase++) {
                String[] parts = sc.nextLine().split(" ");
                int n = Integer.parseInt(parts[0]);
                int x = Integer.parseInt(parts[1]);
                int y = Integer.parseInt(parts[2]);
                List<Long> nums = new ArrayList<>();
                parts = sc.nextLine().split(" ");
                for (int i = 0; i < n; i++) 
                    nums.add((long) Long.parseLong(parts[i]));
                //process
                TreeSet<Long> pq = new TreeSet<>();
                for (long num : nums) pq.add(num);

                while (pq.size() > 1) {
                    long largest = pq.pollLast();
                    long smallest = pq.pollFirst();
                    while (largest > 0) { largest -= x; smallest += y; }
                    pq.add(smallest);
                    System.out.println("pq: " + pq);
                }
                //output | does not work :(
                System.out.println("result: " + pq.pollFirst());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
