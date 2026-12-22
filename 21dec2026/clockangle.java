import java.util.Scanner;
public class clockangle {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter hour and minute:");
        int hour = scan.nextInt();
        int minute = scan.nextInt();
        double hourAngle = (hour % 12)*30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourAngle - minuteAngle);
        if (angle > 180) {
            angle = 360 - angle;
        }
        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n",hour,minute,angle);
        scan.close();
    }
}

