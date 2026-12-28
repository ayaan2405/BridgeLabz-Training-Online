import java.util.Scanner;

public class primefactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        System.out.print("Prime Factors of " + n + ": ");

        boolean first = true;

        for (int d = 2; d <= n / d; d++) {
            while (n % d == 0) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(d);
                first = false;
                n = n / d;
            }
        }
        if (n > 1) {
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(n);
        }
        sc.close();
    }
}
