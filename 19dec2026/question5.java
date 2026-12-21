public class question5 {
    public static void main(String[] args) {
        int[] boxes = {1, 2, 4, 5, 6};
        int n = boxes.length + 1;
        int expectSum = n * (n + 1) / 2;
        int actSum = 0;
        for(int i = 0; i<boxes.length;i++){
            actSum += boxes[i];
        }
        int missing = expectSum - actSum;
        System.out.println("Missing Seal Number: " + missing);
    }
}
