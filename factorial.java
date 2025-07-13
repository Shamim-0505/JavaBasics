import java.util.*;
public class factorial {
    public static int fact(int a) {
        int fact=1;
        for(int i=1;i<=a;i++) {
            fact*=i;
        }
        return fact;
            
    }
    public static void main(String args[]) {
        // try(Scanner sc = new Scanner(System.in)) {
        //     System.out.print("Enter a number: ");
        //     int n = sc.nextInt();
        //     int fact = 1;

        //     for(int i=1;i<=n;i++) {
        //         fact*=i;
        //     }

        //     System.out.println("The factorial of "+n+ "is: " +fact);
        // }
 
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int n = sc.nextInt();

            int factorial = fact(n);
            System.out.println("Factorial of " +n+ " is: " +factorial);
        }
    }
}
