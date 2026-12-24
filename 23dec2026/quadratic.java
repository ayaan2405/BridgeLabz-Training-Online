import java.util.Scanner;

public class quadratic {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = scan.nextDouble();

        System.out.print("Enter b: ");
        double b = scan.nextDouble();

        System.out.print("Enter c: ");
        double c = scan.nextDouble();

        if (a == 0) {
            System.out.println("Invalid Quadratic Equation");
        } else {
            double D = (b*b)-(4*a*c);
            if (D > 0) {
                double root1 = (-b + Math.sqrt(D)) / (2 * a);
                double root2 = (-b - Math.sqrt(D)) / (2 * a);
                System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", D);
                System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
            } else if (D == 0) {
                double root = -b / (2 * a);
                System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", D);
                System.out.printf("Root: %.2f%n", root);
            } else {
                System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", D);
            }
        }
        scan.close();
    }
}