import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int n = sc.nextInt();
            int rev = 0;
            int originalNum = n;

            while(n>0) {
                int lastDigit = n%10;
                n/=10;
                rev = (rev*10) + lastDigit;
            }

            if(rev==originalNum) {
                System.out.println(originalNum+ " is a palindrome.");
            }else {
                System.out.println(originalNum+ " is not a palindrome.");
            }
        }
    }
}
