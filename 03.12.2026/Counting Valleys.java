import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String path = sc.next();

        int level = 0;
        int valleys = 0;

        for (int i = 0; i < n; i++) {
            if (path.charAt(i) == 'U') {
                level++;
            } else {
                level--;
            }

            // A valley ends when Gary steps up to sea level.
            if (level == 0 && path.charAt(i) == 'U') {
                valleys++;
            }
        }

        System.out.println(valleys);
        sc.close();
    }
}
