import java.util.Scanner;

public class bakery {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter number of bread loaves: ");
        int loaves = scan.nextInt();

        System.out.print("Enter number of butter buns: ");
        int buns = scan.nextInt();

        double breadPrice = 40.00;
        double bunPrice = 15.00;
        double bagFee = 5.00;

        double breadTotal = loaves * breadPrice;
        double bunTotal = buns * bunPrice;

        double total = breadTotal + bunTotal + bagFee;
        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n", loaves, breadTotal);

        System.out.printf("Butter Buns (%d x Rs 15.00) : Rs %.2f%n",buns, bunTotal);

        System.out.printf("Carry Bag Fee : Rs %.2f%n", bagFee);
        System.out.printf("Total Payable : Rs %.2f%n", total);
        scan.close();
    }
}

