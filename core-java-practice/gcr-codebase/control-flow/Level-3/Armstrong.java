import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number");
        int n = sc.nextInt();

        int a = n;
        int s = 0;

        while (a != 0) {
            int d = a % 10;
            s = s + (d * d * d);
            a = a / 10;
        }

        if (s == n) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}