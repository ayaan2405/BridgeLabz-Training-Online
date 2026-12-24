import java.util.Scanner;

public class access {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        boolean view = (code & 1) != 0;
        boolean edit = (code & 2) != 0;
        boolean delete = (code & 4) != 0;

        System.out.println("View: " + (view ? "Yes" : "No"));
        System.out.println("Edit: " + (edit ? "Yes" : "No"));
        System.out.println("Delete: " + (delete ? "Yes" : "No"));

        sc.close();
    }
}