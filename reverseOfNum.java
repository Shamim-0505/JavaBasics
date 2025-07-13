import java.util.*;
public class reverseOfNum {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int n = sc.nextInt();

            while(n>0) {
                int lastDigit = n%10;
                System.out.print(lastDigit);
                n/=10;
            }
        }
    }
}
