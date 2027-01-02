import java.util.Scanner;

public class overlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Shelf A: ");
        int n1 = sc.nextInt();

        int[] a = new int[n1];

        System.out.println("Enter elements of Shelf A in ascending order:");
        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter size of Shelf B: ");
        int n2 = sc.nextInt();

        int[] b = new int[n2];

        System.out.println("Enter elements of Shelf B in ascending order:");
        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }

        int[] common = new int[Math.min(n1, n2)];

        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (a[i] == b[j]) {
                if (k == 0 || common[k - 1] != a[i]) {
                    common[k] = a[i];
                    k++;
                }

                i++;
                j++;
            } else if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
        }

        System.out.print("Unique Shared Codes: [");

        for (int x = 0; x < k; x++) {
            System.out.print(common[x]);

            if (x < k - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");

        sc.close();
    }
}
