import java.util.Scanner;
public class nextday {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter date in format DD MM YYYY");
        int day = scan.nextInt();
        int month = scan.nextInt();
        int year = scan.nextInt();
        int days = 0;
        if (month == 4||month == 6||month == 9 ||month == 11) {
            days = 30;
        }
        else if (month == 2) {
            if (year % 400 == 0 ||(year%4==0&&year%100!=0)) {
                days = 29;
            }
            else {
                days = 28;
            }
        }
        else {
            days = 31;
        }
        if (day < days) {
            day++;
        }
        else {
            day = 1;
            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }
        System.out.printf("Next Date: %02d-%02d-%04d%n",day,month,year);
        scan.close();
    }
}

