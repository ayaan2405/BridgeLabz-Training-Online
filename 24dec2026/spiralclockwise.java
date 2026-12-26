import java.util.Scanner;
import java.util.Arrays;

public class spiralclockwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        System.out.println("Enter array elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = cols - 1;
        int[] result = new int[rows * cols];
        int k = 0;
        while (top <= bottom && left <= right) {

            for (int i = left; i <= right; i++) {
                result[k] = arr[top][i];
                k++;
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                result[k] = arr[i][right];
                k++;
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result[k] = arr[bottom][i];
                    k++;
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result[k] = arr[i][left];
                    k++;
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + Arrays.toString(result));

        sc.close();
    }
}