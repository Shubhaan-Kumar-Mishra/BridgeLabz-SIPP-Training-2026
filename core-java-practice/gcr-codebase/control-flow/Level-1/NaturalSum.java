import java.util.Scanner;

public class NaturalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n > 0) {
            int s = n * (n + 1) / 2;
            System.out.println("The sum of first " + n + " natural numbers is " + s);
        } else {
            System.out.println("Error");
        }
    }
}