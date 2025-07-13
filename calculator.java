import java.util.*;

public class calculator {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            System.out.print("Enter the operation(+,-,*,/,%): ");
            char op = sc.next().charAt(0);

            switch(op) {
                case '+' -> System.out.println("The addition of " +a+ " and " +b+ " is: " +(a+b));
    
                case '-' -> System.out.println("The subtraction of " +a+ " and " +b+ " is: " +(a-b));
                case '*' -> System.out.println("The multiplication of " +a+ " and " +b+ " is: " +(a*b));
                case '/' -> {
                    if(b!=0){
                        System.out.println("The division of " +a+ " and " +b+ " is: " +(a/b));
                    }else{
                        System.out.println("Division with zero is not possible!");
                    }    
                }
                case '%' -> System.out.println("The remainder of " +a+ " and " +b+ " is: " +(a%b));   
                default -> System.out.println("Please enter a valid operator!");                 
            }
        }
    }    
}
