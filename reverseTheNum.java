import java.util.*;
public class reverseTheNum {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int rev = 0;

            while(n>0) {
                int lastDigit = n%10;
                n/=10;
                rev = (rev*10) +lastDigit;
            }
            System.out.println("Reverse of the given number is: " +rev);
        }
    }
}
