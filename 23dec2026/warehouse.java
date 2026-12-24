import java.util.Scanner;

public class warehouse {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter coordinates of Zone 1:");
        System.out.print("x1: ");
        double x1 = scan.nextDouble();

        System.out.print("y1: ");
        double y1 = scan.nextDouble();

        System.out.print("x2: ");
        double x2 = scan.nextDouble();

        System.out.print("y2: ");
        double y2 = scan.nextDouble();

        System.out.println("Enter coordinates of Zone 2:");
        System.out.print("x3: ");
        double x3 = scan.nextDouble();

        System.out.print("y3: ");
        double y3 = scan.nextDouble();

        System.out.print("x4: ");
        double x4 = scan.nextDouble();

        System.out.print("y4: ");
        double y4 = scan.nextDouble();

        double width = Math.min(x2, x4) - Math.max(x1, x3);
        double height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            double area = width * height;
            System.out.printf("Zones Overlap: Yes | Overlap Area: %.2f sq.m.%n", area);
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m.");
        }
        scan.close();
    }
}