import java.util.Scanner;
public class harryage {
    public static void main(String[] args) {
        int birthYear = 2000;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Current Year: ");
        int currentYear = sc.nextInt();

        int age = currentYear - birthYear;

        System.out.println("Harry's age in " + currentYear + " is " + age);
        sc.close();
    }
}
