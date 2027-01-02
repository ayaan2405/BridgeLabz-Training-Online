import java.util.Scanner;

public class perimetersum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][4];

        System.out.println("Enter elements of the 3x4 grid:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int borderSum = 0;
        int interiorSum = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {

                if (i == 0 || i == 2 || j == 0 || j == 3) {
                    borderSum += arr[i][j];
                } else {
                    interiorSum += arr[i][j];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum : " + interiorSum);

        sc.close();
    }
}
