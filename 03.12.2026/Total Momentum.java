import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long totalMomentum = 0;

        // Each input line contains mass followed by velocity.
        for (int i = 0; i < n; i++) {
            int mass = sc.nextInt();
            int velocity = sc.nextInt();

            totalMomentum += (long) mass * velocity;
        }

        System.out.println(totalMomentum);
        sc.close();
    }
}
