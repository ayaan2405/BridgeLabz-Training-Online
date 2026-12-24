import java.util.Scanner;

public class hoteltariffs {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = scan.next().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = scan.nextInt();

        System.out.print("Peak Season (true/false): ");
        boolean peak = scan.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = scan.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = scan.nextBoolean();

        double baseRate = 0;

        switch (room) {
            case 'S':
                baseRate = 2500;
                break;
            case 'D':
                baseRate = 4000;
                break;
            case 'U':
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                scan.close();
                return;
        }

        double nightlyRate = baseRate;

        if (peak) {
            nightlyRate += baseRate * 0.25;
        }

        if (weekend) {
            nightlyRate += 500;
        }

        if (breakfast) {
            nightlyRate += 350;
        }

        double total = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        scan.close();
    }
}