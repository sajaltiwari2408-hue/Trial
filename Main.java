    
import java.util.*  ;

public class Main {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    while (true) {
        System.out.println("Choose operation :\n1.Addition\n2.Subtraction\n3.Multiplication\n4.Division\n0.Exit");
        int n = sc.nextInt();
        if (n == 0) {
            System.out.println("Exiting calculator.");
            break;
        }
        System.out.println("Enter the Numbers:");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();
        switch(n) {
            case 1:
                System.out.println("Addition = " + (num1 + num2));
                break;
            case 2:
                System.out.println("Subtraction = " +(num1 - num2));
                break;
            case 3:
                System.out.println("Multiplication = " + (num1 * num2));
                break;
            case 4:
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                }else{
                    System.out.println("Division = "+ (double)num1 / num2);
                }
                break;
            default:
                System.out.println("Invalid operation");
                break;
        }
    }
    sc.close();
   }
}