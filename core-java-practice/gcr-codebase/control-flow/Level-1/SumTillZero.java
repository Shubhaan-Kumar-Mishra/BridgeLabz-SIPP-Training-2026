import java.util.Scanner;

public class SumTillZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double t = 0.0;

        System.out.print("Enter number: ");
        double n = sc.nextDouble();

        while (n != 0) {
            t = t + n;

            System.out.print("Enter number: ");
            n = sc.nextDouble();
        }

        System.out.println("Total = " + t);
    }
}