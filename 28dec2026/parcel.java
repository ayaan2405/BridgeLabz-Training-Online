import java.util.Scanner;

public class parcel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Is the parcel fragile? (true/false): ");
        boolean fragile = sc.nextBoolean();

        System.out.print("Is the parcel perishable? (true/false): ");
        boolean perishable = sc.nextBoolean();

        System.out.print("Is the parcel express? (true/false): ");
        boolean express = sc.nextBoolean();

        System.out.print("Enter delivery distance in km: ");
        int distance = sc.nextInt();

        int score = 0;

        if (fragile) {
            score += 40;
        }

        if (perishable) {
            score += 50;
        }

        if (express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);

        sc.close();
    }
}
