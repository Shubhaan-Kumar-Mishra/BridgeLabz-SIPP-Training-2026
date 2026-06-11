import java.util.Scanner;

class Calculator
{
    int a;
    int b;
    int c;

    public Calculator(int a, int b, int c)
    {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public void add(int a, int b)
    {
        c = a + b;
        System.out.println(c);
    }

    public void subtract(int a, int b)
    {
        c = a - b;
        System.out.println(c);
    }

    public static void main(String[] args)
    {
        System.out.println("Enter your choice from menu");
        System.out.println("1.Add\n2.Subtract\n3.Multiply\n4.Divide");

        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        switch(choice)
        {
            case 1:calc.add(10,20);
                
                break;
            case 2:calc.subtract(30,10);            
                
                break;
            case 3:calc.multiply(10,20);
               
                break;
            case 4:calc.divide(30,10);
                
                break;
            default:
                System.out.println("Wrong choice");
        }
    }
}