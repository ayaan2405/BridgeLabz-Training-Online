import java.util.Scanner;
public class loanapproval {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int score = scan.nextInt();

        System.out.print("Enter Annual Income: ");
        double income = scan.nextDouble();

        System.out.print("Enter Debt Ratio: ");
        double debt = scan.nextDouble();

        String decision;

        if (score < 600) {
            decision = "Rejected";
        }
        else if (score >= 750 && debt <= 40) {
            decision = "Approved (Prime 9.0%)";
        }
        else if (score >= 600 && score <= 749 &&
                 debt <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        }
        else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);

        scan.close();
    }
}
