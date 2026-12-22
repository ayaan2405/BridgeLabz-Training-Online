import java.util.Scanner;

public class roadtrip {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter total distance (km): ");
        double distance = scan.nextDouble();

        System.out.print("Enter car mileage (km/L): ");
        double mileage = scan.nextDouble();

        System.out.print("Enter petrol price (Rs/L): ");
        double petrolPrice = scan.nextDouble();

        System.out.print("Enter number of friends: ");
        int friends = scan.nextInt();

        double fuelNeeded = distance / mileage;

        double totalCost = fuelNeeded * petrolPrice;

        double share = totalCost / friends;

        System.out.printf("Fuel Needed : %.2f L%n", fuelNeeded);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalCost);
        System.out.printf("Share Per Head : Rs %.2f%n", share);

        scan.close();
    }
}

