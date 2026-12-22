import java.util.Scanner;
public class cargoques {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter zone (N/S/E/W): ");
        char zone = scan.next().charAt(0);
        System.out.print("Enter weight: ");
        double weight = scan.nextDouble();
        System.out.print("Is the cargo hazardous? (true/false): ");
        boolean hazardous = scan.nextBoolean();
        System.out.print("Is the cargo priority? (true/false): ");
        boolean priority = scan.nextBoolean();
        double rate=0;
        if (zone == 'N') {
            rate = 12;
        }
        else if (zone == 'S') {
            rate = 15;
        }
        else if (zone == 'E') {
            rate = 18;
        }
        else if (zone == 'W') {
            rate = 14;
        }
        double basecharge = weight * rate;
        double heavyfee = 0;
        if (weight > 50) {
            heavyfee = basecharge * 0.10;
        }
        double hazardfee = 0;
        if (hazardous) {
            hazardfee = 500;
        }
        double total = basecharge + heavyfee + hazardfee;
        if (priority) {
            total = total * 1.25;
        }
        System.out.printf("Zone Base Charge : Rs %.2f%n", basecharge);
        System.out.printf("Heavy Fee : Rs %.2f%n", heavyfee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardfee);
        System.out.printf("Priority Total : Rs %.2f%n", total);
        scan.close();
    }
}