import java.util.Scanner;

public class armstrongnum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scan.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scan.nextInt();

        System.out.print("Enter third number: ");
        int num3 = scan.nextInt();

        int[] numbers = {num1, num2, num3};

        for (int num : numbers) {
            int original = num;
            int sum = 0;
            while (num > 0) {
                int digit = num % 10;
                sum += digit * digit * digit;
                num = num / 10;
            }
            if (sum == original) {
                System.out.println(original + " -> Special Match");
            }
            else {
                System.out.println(original + " -> Regular");
            }
        }
        scan.close();
    }
}