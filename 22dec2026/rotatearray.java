import java.util.Scanner;
import java.util.Arrays;

public class rotatearray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = scan.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }

        System.out.print("Enter number of left rotations: ");
        int k = scan.nextInt();

        k = k % n;

        int[] rotated = new int[n];

        for (int i = 0; i < n; i++) {
            rotated[i] = arr[(i + k) % n];
        }
        System.out.println("Updated Shelf: " + Arrays.toString(rotated));
        scan.close();
    }
}

