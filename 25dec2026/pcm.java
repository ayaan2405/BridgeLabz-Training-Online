import java.util.Scanner;
public class pcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter mark in Maths: ");
        int maths = sc.nextInt();

        System.out.print("Enter mark in Physics: ");
        int physics = sc.nextInt();

        System.out.print("Enter mark in Chemistry: ");
        int chemistry = sc.nextInt();

        double average = (maths + physics + chemistry) / 3.0;

        System.out.println("Sam's average mark in PCM is " + average);
        sc.close();
    }
}
