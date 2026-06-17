import java.util.Scanner;
public class MetroFare {
    public static void main(String[] args) {
        double balance=600.00;
        while (balance>0)
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("--------------------------------------------------------------");
            System.out.println("Enter the number of people travelling:");
            int people=sc.nextInt();
            System.out.println("Choose the line you want to travel: Choose-1. Red Line 2. Blue Line 3. Green Line");
            int line=sc.nextInt();
            System.out.println("Enter the distance in KM ot TYPE -1 to exit:");
            double distance=sc.nextDouble();
            if (distance == -1) {

                break;
            }
            double fare=(distance<=5)? 10 : (distance<=10)? 20 :(distance<=20)? 30 : 800;
            fare=fare*people;
            double finalBalance=balance-fare;
            
            if(balance>fare){
            System.out.println("Your fare is: " + fare);
            System.out.println("Your remaining balance is: " + finalBalance);
            }
            else{
                System.out.println("Sorry, you can not travel");
                break;
            }
            balance=finalBalance;
            System.out.println("Thank You for Travelling with Agra Metro");
            System.out.println("--------------------------------------------------------------");
        }
    }
    
}
// add the option for passeneger to choose the line and calculate the fare accordingly. For example, if the passenger chooses
//  the red line, the fare is 10 for the first 5 km, 20 for the next 5 km, and so on. If the passenger chooses the blue line
// , the fare is 15 for the first 5 km, 25 for the next 5 km, and so on.