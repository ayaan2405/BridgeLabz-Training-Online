import java.util.Scanner;

public class stock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of days: ");
        int n = sc.nextInt();
        int[] prices = new int[n];

        System.out.println("Enter stock prices for " + n + " days:");

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int minPrice = prices[0];
        int maxProfit = 0;

        int buyPrice = prices[0];
        int sellPrice = prices[0];

        for (int i = 1; i < n; i++) {

            int profit = prices[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit+ " (Buy @ Rs " + buyPrice
                + ", Sell @ Rs " + sellPrice + ")");

        sc.close();
    }
}
