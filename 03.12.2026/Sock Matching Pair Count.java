
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of socks:");
        int n = sc.nextInt();

        int[] ar = new int[n];
        boolean[] paired = new boolean[n];

        System.out.println("Enter the sock colors:");

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int count = 0;

        for (int i = 0; i < n; i++) {

            if (paired[i] == false) {

                for (int j = i + 1; j < n; j++) {

                    if (ar[i] == ar[j] && paired[j] == false) {

                        count++;

                        paired[i] = true;
                        paired[j] = true;

                        break;
                    }
                }
            }
        }

        System.out.println("Number of pairs: " + count);

        sc.close();
    }
}
