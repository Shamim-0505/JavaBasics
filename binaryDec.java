import java.util.*;
public class binaryDec {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a binary number: ");
            int n = sc.nextInt();
            int binNum = n;
            
            int pow = 0;
            int dec = 0;

            while(binNum>0) {
                int lastDigit = binNum%10;
                binNum/=10;
                dec = dec + (lastDigit * (int)Math.pow(2,pow));
                pow++;
            }

            System.out.println("decimal of " +n+ " = "+dec);
        }
    }
}
