import java.util.Scanner;

public class Main {
    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int limit = sc.nextInt();
        boolean found = false;

        // Euclid's formula generates Pythagorean triplets:
        // a = m*m - n*n, b = 2*m*n, c = m*m + n*n.
        for (int m = 2; m * m + 1 <= limit; m++) {
            for (int n = 1; n < m; n++) {
                // These conditions generate primitive triplets.
                if (gcd(m, n) == 1 && (m - n) % 2 != 0) {
                    int a = m * m - n * n;
                    int b = 2 * m * n;
                    int c = m * m + n * n;

                    // Include all positive multiples whose values do not exceed limit.
                    for (int k = 1; k * c <= limit; k++) {
                        System.out.println((k * a) + " " + (k * b) + " " + (k * c));
                        found = true;
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No triplets found");
        }

        sc.close();
    }
}
