import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println(0);
            sc.close();
            return;
        }

        int previous = sc.nextInt();
        int count = 0;

        for (int i = 1; i < n; i++) {
            int current = sc.nextInt();

            if (current < previous) {
                count++;
            }

            previous = current;
        }

        System.out.println(count);
        sc.close();
    }
}
