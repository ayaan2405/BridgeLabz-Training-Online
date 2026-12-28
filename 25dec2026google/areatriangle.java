import java.util.Scanner;

public class areatriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base in inches: ");
        double base = sc.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = sc.nextDouble();

        double areaInches = 0.5 * base * height;

        double baseCm = base * 2.54;
        double heightCm = height * 2.54;

        double areaCm = 0.5 * baseCm * heightCm;

        System.out.println("Area in square inches: " + areaInches);
        System.out.println("Area in square centimeters: " + areaCm);

        sc.close();
    }
}