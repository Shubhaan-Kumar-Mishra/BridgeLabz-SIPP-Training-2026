import java.util.Scanner;

public class GF{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int g = 1;

        for (int i = n - 1; i >= 1; i--) {
            if (n % i == 0) {
                g = i;
                break;
            }
        }

        System.out.println("Greatest Factor = " + g);
    }
}