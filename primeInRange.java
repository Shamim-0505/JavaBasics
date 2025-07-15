import java.util.*;
public class primeInRange {
    public static boolean isPrime(int n) {
        for(int i=2;i<=n-1;i++) {
            if(n%i==0) {
                return false;
            }
        }
        return true;
    }
    public static void primesInRange(int n) {
        for(int i=2;i<=n;i++) {
            if(isPrime(i)==true) {
                System.out.print(i +" ");
            }
        }
    }
    public static void main(String ags[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the range: ");
            int n = sc.nextInt();

            primesInRange(n);

        
        }
    }
}
