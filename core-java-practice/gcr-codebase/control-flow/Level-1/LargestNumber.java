import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println("first largest? " + (a > b && a > c));
        System.out.println("second largest? " + (b > a && b > c));
        System.out.println("third largest? " + (c > a && c > b));
    }
}