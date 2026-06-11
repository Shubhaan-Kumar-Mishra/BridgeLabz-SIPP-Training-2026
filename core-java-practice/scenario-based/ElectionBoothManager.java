import java.util.Scanner;

public class ElectionBoothManager {
    public static void main(String[] args) {
        int age;
        int vote;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Age: ");
        age = sc.nextInt();
        if (age < 18){
            System.out.println("you are not eligible to vote");
        }
        else{
            System.out.println("you are eligible to vote");
            System.out.println("Enter Your Vote 1,2,3,4");
            vote = sc.nextInt();
            if (vote == 1) {
                System.out.println("You voted for Candidate A");
            }
            else if (vote == 2) {
                System.out.println("You voted for Candidate B");
            }
            else if (vote == 3) {
                System.out.println("You voted for Candidate C");
            }
            else if (vote == 4) {
                System.out.println("You voted for Candidate D");
            }
            else {
                System.out.println("Invalid Vote!");
            }
        }

    }    
}
