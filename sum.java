import java.util.*;

public class sum {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("enter n: ");
            int n = sc.nextInt();

            int sum = 0;
            int count = 1;

            while(count<=n) {
                sum+=count;
                count++;
            }

            System.out.println("The sum of first " +n+ " natural numbers is: " +sum);
        }
    }    
}
