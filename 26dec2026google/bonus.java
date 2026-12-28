import java.util.Scanner;

public class bonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter years of service: ");
        int years = sc.nextInt();

        double bonus = 0;

        if (years > 5) {
            bonus = salary * 5 / 100;
        }

        System.out.println("The bonus amount is: " + bonus);
        System.out.println("Total salary after bonus is: " + (salary + bonus));

        sc.close();
    }
}
