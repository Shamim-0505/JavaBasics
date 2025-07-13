import java.util.*;
public class sumEvenOdd {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            int n;
            int choice;
            int evenSum = 0;
            int oddSum = 0;

            do { 
                System.out.print("Enter a number: ");
                n = sc.nextInt();

                if(n%2==0) {
                    evenSum+=n;
                }else {
                    oddSum+=n;
                }

                System.out.print("Do you want to continue? Press 1 for yes and 0 for no!");
                choice = sc.nextInt();
            } while (choice==1);

            System.out.println("Sum of even integers: " +evenSum);
            System.out.println("Sum of odd integers: " +oddSum);
        }
    }
}
