import java.util.Scanner;
public class pensdivide {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of pens: ");
        int pens = sc.nextInt();

        System.out.print("Enter the number of students: ");
        int students = sc.nextInt();

        int pensPerStudent = pens / students;
        int remainingPens = pens % students;

        System.out.println("The Pen Per Student is " + pensPerStudent +
                " and the remaining pen not distributed is " + remainingPens);
        sc.close();
    }
}