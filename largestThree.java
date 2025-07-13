import java.util.*;

public class largestThree {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the first number:");
            int a = sc.nextInt();
            System.out.print("Enter the second number:");
            int b = sc.nextInt();
            System.out.print("Enter the third number:");
            int c = sc.nextInt();

            if(a>=b && a>=c) {
                System.out.println(a + " is max.");
            }else if(b>=c) {
                System.out.println(b + " is max.");
            }else {
                System.out.println(c + " is max.");
            }
        }
    }
}
