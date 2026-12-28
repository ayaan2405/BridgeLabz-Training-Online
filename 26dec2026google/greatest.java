import java.util.Scanner;

public class greatest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();

        if (number > 0) {
            int greatestFactor = 1;
            int counter = number - 1;

            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }

                counter--;
            }

            System.out.println("Greatest factor of " + number
                    + " beside itself is " + greatestFactor);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        sc.close();
    }
}
