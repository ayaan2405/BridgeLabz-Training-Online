import java.util.Scanner;

public class income {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter salary:");
        double salary = sc.nextDouble();

        System.out.println("Enter bonus:");
        double bonus = sc.nextDouble();

        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary +
                " and bonus is INR " + bonus +
                ". Hence Total Income is INR " + totalIncome);

        sc.close();
    }
}
