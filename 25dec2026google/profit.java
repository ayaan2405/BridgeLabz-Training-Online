import java.util.Scanner;
public class profit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Cost Price: ");
        int costPrice = sc.nextInt();

        System.out.print("Enter Selling Price: ");
        int sellingPrice = sc.nextInt();

        int profit = sellingPrice - costPrice;

        double profitPercentage = (double) profit / costPrice * 100;

        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice
                + "\n\nThe Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage);
        sc.close();
    }
}