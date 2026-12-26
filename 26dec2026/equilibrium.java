import java.util.Scanner;

public class equilibrium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of crates:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int total = 0;

        System.out.println("Enter crate weights:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        int leftSum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {

            int rightSum = total - leftSum - arr[i];

            if (leftSum == rightSum) {
                System.out.println("Balance Point: Slot " + (i + 1)
                        + " (Weight: " + arr[i] + ")");
                found = true;
                break;
            }

            leftSum += arr[i];
        }

        if (!found) {
            System.out.println("No Balance Point");
        }

        sc.close();
    }
}