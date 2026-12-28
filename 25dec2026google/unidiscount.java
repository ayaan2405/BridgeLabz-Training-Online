import java.util.Scanner;
public class unidiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the fee: ");
        double fee = sc.nextDouble();

        System.out.print("Enter the discount percentage: ");
        double discountPercent = sc.nextDouble();

        double discount = fee * discountPercent / 100;
        double discountedFee = fee - discount;

        System.out.println("The discount amount is INR " + discount +
                " and final discounted fee is INR " + discountedFee);
        sc.close();
    }
}
