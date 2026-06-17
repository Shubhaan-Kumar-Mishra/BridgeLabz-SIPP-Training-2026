import java.util.Scanner;

public class Friends {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a1 = sc.nextInt();
        int a2 = sc.nextInt();
        int a3 = sc.nextInt();

        double h1 = sc.nextDouble();
        double h2 = sc.nextDouble();
        double h3 = sc.nextDouble();

        int y = Math.min(a1, Math.min(a2, a3));
        double t = Math.max(h1, Math.max(h2, h3));

        System.out.println("Youngest Age = " + y);
        System.out.println("Tallest Height = " + t);
    }
}