import java.util.Scanner;

public class ftoc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter temperature in Fahrenheit:");
        double fahrenheit = sc.nextDouble();

        double celsiusResult = (fahrenheit - 32) * 5 / 9;

        System.out.println("The " + fahrenheit +
                " Fahrenheit is " + celsiusResult + " Celsius");

        sc.close();
    }
}