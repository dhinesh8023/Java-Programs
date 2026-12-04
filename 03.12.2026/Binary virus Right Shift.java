import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] values = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = sc.nextInt();
        }

        int spikes = sc.nextInt();

        for (int i = 0; i < n; i++) {
            // Right shift by 'spikes' removes that many least-significant bits.
            values[i] = values[i] >>> spikes;
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(values[i]);
        }
        System.out.println();

        sc.close();
    }
}
