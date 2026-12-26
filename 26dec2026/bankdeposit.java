import java.util.Scanner;

public class bankdeposit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of deposits:");
        int n = sc.nextInt();

        int[] deposits = new int[n];
        int total = 0;

        System.out.println("Enter deposit amounts:");

        for (int i = 0; i < n; i++) {
            deposits[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if (deposits[i] == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            if (deposits[i] == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            System.out.println("Counted slip: Rs " + deposits[i]);
            total = total + deposits[i];
        }
        System.out.println("Audited Valid Total: Rs " + total);
        sc.close();
    }
}
