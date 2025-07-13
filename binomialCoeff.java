import java.util.*;
public class binomialCoeff {
    public static int factorial(int n) {
        int fact = 1;
        for(int i=1;i<=n;i++) {
            fact*=i;
        }
        return fact;
    }

    public static int binomialCoeff(int n, int r) {
        int n_fact = factorial(n);
        int r_fact = factorial(r);
        int nmr_fact = factorial(n-r);

        int binoCoeff = n_fact/(r_fact*nmr_fact);
        return binoCoeff;
    }
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter n: ");
            int n = sc.nextInt();

            System.out.print("Enter r: ");
            int r = sc.nextInt();

            System.out.println("The binomial coeff of the given number is : " +(binomialCoeff(n, r)));


        }
    }
}
