import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;

        // Check every non-negative integer smaller than n.
        for (int value = 0; value < n; value++) {
            if (Integer.bitCount(value) == k) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }
}
