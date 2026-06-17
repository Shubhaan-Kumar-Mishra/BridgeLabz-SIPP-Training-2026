import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight");
        double w = sc.nextDouble();

        System.out.print("Enter height");
        double h = sc.nextDouble();

        h = h / 100;

        double b = w / (h * h);

        System.out.println("BMI = " + b);

        if (b <= 18.4) {
            System.out.println("Underweight");
        } else if (b <= 24.9) {
            System.out.println("Normal");
        } else if (b <= 39.9) {
            System.out.println("Overweight");
        } else {
            System.out.println("Obese");
        }
    }
}