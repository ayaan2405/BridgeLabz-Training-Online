import java.util.Scanner;
public class taxquestion{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter annual income: ");
        double income = scan.nextDouble();
        double basetax = 0;
        if (income > 1200000){
            basetax += (income - 1200000) * 0.15;
            basetax += 70000;
        } 
        else if (income > 700000) {
            basetax += (income - 700000) * 0.10;
            basetax += 20000;
        } 
        else if (income > 300000) {
            basetax += (income - 300000) * 0.05;
        }
        double cess = basetax * 0.04;
        double totaltax = basetax + cess;
        double netincome = income - totaltax;
        System.out.printf("Base Tax : Rs %.2f%n", basetax);
        System.out.printf("Cess : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totaltax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netincome);
        scan.close();
    }
}
