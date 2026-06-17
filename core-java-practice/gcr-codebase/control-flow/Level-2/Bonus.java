import java.util.Scanner;

public class Bonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Salary");
        double s = sc.nextDouble();

        System.out.print("Enter Year");
        int y = sc.nextInt();

        double b = 0;

        if (y > 5) {
            b = s * 0.05;
        }

        System.out.println("Bonus is" + b);
    }
}