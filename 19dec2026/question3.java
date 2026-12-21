public class question3{
    public static void main(String[] args){
        int[][] marks = {{80, 70, 90},{60, 80, 70},{100, 90, 80}};
        int n = marks.length;
        int m = marks[0].length;
        for(int i  =0;i<n;i++){
            int total = 0;
            for(int j = 0;j<m;j++){
                total=total+marks[i][j];
            }
            double avg = (double)total/m;
            System.out.print("Student "+(i+1) +" Avg: "+avg+" | ");
        }
    }
}