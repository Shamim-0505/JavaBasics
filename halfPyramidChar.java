import java.util.*;
public class halfPyramidChar {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter n: ");
            int n = sc.nextInt();
            int m = 65;

            for(int i=1;i<=n;i++) {
                for(int j=1;j<=i;j++) {
                    char ch = (char)m;
                    System.out.print(ch +" ");
                    m++;
                }
                System.out.println();
            }
        }
    }
}
