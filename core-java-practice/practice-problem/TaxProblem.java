import java.util.Scanner;

public class TaxProblem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your income");
        double income = sc.nextDouble();

        double tax;
        String tax_Brackets = "";

        if (income < 10000) {
            tax = income * 0.05;
            tax_Brackets = "5%";
        }
        else if (income <= 50000) {
            tax = income * 0.15;
            tax_Brackets = "15%";
        }
        else {
            tax = income * 0.30;
            tax_Brackets = "30%";
        }

        System.out.println(
            "Your income is " + income +" and your tax is " + tax +" and your tax bracket is " + tax_Brackets
        );
    }
}