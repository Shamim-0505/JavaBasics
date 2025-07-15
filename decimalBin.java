import java.util.*;
public class decimalBin {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a decimal number: ");
            int n = sc.nextInt();
            int decNum =n;

            int pow = 0;
            int binNum = 0;
            
            while(decNum>0) {
                int rem = decNum%2;
                decNum/=2;
                binNum = binNum + (rem*(int)Math.pow(10,pow));
                pow++;
            }

            System.out.println("The binary digit of "+n+ " = " +binNum);
        }
    }
}
