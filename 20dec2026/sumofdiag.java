public class sumofdiag{
    public static void main(String[] args){
        int principalSum = 0;
        int secondarySum = 0;
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    principalSum += matrix[i][j];
                }
                if (i + j == n - 1) {
                    secondarySum += matrix[i][j];
                }
            }
        }
        System.out.println("Principal Diagonal: " + principalSum);
        System.out.println("Secondary Diagonal: " + secondarySum);
    }
}