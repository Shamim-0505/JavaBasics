import java.util.*;

public class incomeTax {
    public static void main(String args[]) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter your income:");
            int income = sc.nextInt();

            if(income<500000) {
                System.out.println("Your tax is 0%");
                System.out.println("Your final ctc is:" +income);
            }else if(income>=500000 && income<1000000) {
                System.out.println("Your tax is 20%");
                int ctc = income-(income*20)/100;
                System.out.println("Your final ctc is:" +ctc); 
            }else {
                System.out.println("Your tax is 30%");
                int ctc = income - (income*30)/100;
                System.out.println("Your final ctc is:" +ctc);
            }
        }

    }    
}
