import java.util.Scanner;

public class thermostat {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = scan.next().charAt(0);

        System.out.print("Enter Room Temperature: ");
        double temp = scan.nextDouble();

        String mode;
        double targetTemp;

        if (season == 'S') {
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = 22;
            } 
            else if (temp >= 23) {
                mode = "Eco Cool";
                targetTemp = 24;
            } 
            else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } 
        else if (season == 'W') {

            if (temp < 16) {
                mode = "High Heat";
                targetTemp = 24;
            } 
            else if (temp <= 22) {
                mode = "Eco Heat";
                targetTemp = 21;
            } 
            else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } 
        else {
            System.out.println("Invalid Season");
            scan.close();
            return;
        }

        System.out.println("Active Mode: " + mode);
        System.out.printf("Recommended Target Temperature: %.2f C%n", targetTemp);

        scan.close();
    }
}