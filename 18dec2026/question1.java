public class question1{
    public static void main(String[] args){
        int[] units = {180,220,195,310,275,200};
        int n = units.length;
        int total = 0;
        int peakmonth = 1;
        int peakunit = units[0];
        for(int i  =0;i<n;i++){
            total=total+units[i];
            if(units[i]>peakunit){
                peakunit = units[i];
                peakmonth = i+1;
            }
        }
        double avg = (double)total/n;
        int above = 0;
        for(int i =0;i<n;i++){
            if(units[i]>avg){
                above++;
            }
        }
        System.out.println("Average units: " + avg);
        System.out.println("Peak month: " + peakmonth);
        System.out.println("Number of months above average: " + above);
    }
}