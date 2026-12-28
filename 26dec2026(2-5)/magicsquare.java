import java.util.Scanner;

public class magicsquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter elements of 3x3 matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int target = 0;

        for (int j = 0; j < 3; j++) {
            target += arr[0][j];
        }

        boolean isMagic = true;

        for (int i = 0; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum += arr[i][j];
            }

            if (sum != target) {
                isMagic = false;
                break;
            }
        }

        if (isMagic) {
            for (int j = 0; j < 3; j++) {
                int sum = 0;

                for (int i = 0; i < 3; i++) {
                    sum += arr[i][j];
                }

                if (sum != target) {
                    isMagic = false;
                    break;
                }
            }
        }

        if (isMagic) {
            int diagonal1 = 0;
            int diagonal2 = 0;

            for (int i = 0; i < 3; i++) {
                diagonal1 += arr[i][i];
                diagonal2 += arr[i][2 - i];
            }

            if (diagonal1 != target || diagonal2 != target) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Magic Square Check: Not Magic");
        }

        sc.close();
    }
}