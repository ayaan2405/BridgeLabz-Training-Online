import java.util.Scanner;

public class waterbill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage in kL: ");
        double usage = sc.nextDouble();

        double usageCharge;
        double rebate = 0;
        double levy = 0;
        double total;

        if (usage <= 20) {
            usageCharge = usage * 15;
        } else if (usage <= 50) {
            usageCharge = (20 * 15) + ((usage - 20) * 28);
        } else {
            usageCharge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }

        if (usage < 15) {
            rebate = 100;
        } else if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        total = usageCharge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f%n",
                usageCharge, levy, total);

        sc.close();
    }
}
