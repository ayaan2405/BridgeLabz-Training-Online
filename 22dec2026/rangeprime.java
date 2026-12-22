import java.util.Scanner;

public class rangeprime {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = scan.nextInt();

        System.out.print("Enter ending number: ");
        int end = scan.nextInt();

        int count = 0;

        System.out.print("Primes (" + start + "-" + end + "): ");

        boolean first = true;
        for (int i = start; i <= end; i++) {

            boolean isPrime = true;
            if (i <= 1) {
                isPrime = false;
            }
            else {
                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }
            if (isPrime) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(i);
                first = false;
                count++;
            }
        }
        System.out.println(" | Count: " + count);
        scan.close();
    }
}
