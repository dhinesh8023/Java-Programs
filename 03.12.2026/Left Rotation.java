import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int d = sc.nextInt();
        int[] ar = new int[n];

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        d = d % n;

        for (int i = 0; i < n; i++) {
            int value = ar[(i + d) % n];
            System.out.print(value);
            if (i < n - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();

        sc.close();
    }
}
