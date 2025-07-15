import java.util.*;
public class function {
    public static int product(int n, int m) {
        int pdt = n*m;
        return pdt;
    }
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a: ");
            int a = sc.nextInt();
            System.out.print("Enter b: ");
            int b = sc.nextInt();

            product(a, b);
            System.out.println("The product of "+a+ " and "+b+ " = " +(a*b));
        }
    }
}


