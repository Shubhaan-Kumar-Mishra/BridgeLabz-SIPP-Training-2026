import java.util.Scanner;

public class MayaFitness {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Your Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter Your Height (m): ");
        double height = sc.nextDouble();

        double bmi = weight / (height * height);

        System.out.println("BMI = " + bmi);

        if (bmi < 18.5) {
            System.out.println(name + ", you are Underweight");
        } else if (bmi < 25) {
            System.out.println(name + ", you are Normal");
        } else{
            System.out.println(name + ", you are Overweight");
        }

        sc.close();
    }
}