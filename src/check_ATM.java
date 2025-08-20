import java.util.Scanner;
public class check_ATM {
    public static void main(String [] args ){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter withdraw amount: ");
        double balance=1500.00;
        double withdrawAmount= sc.nextDouble();

        if (withdrawAmount<=0) {
            System.out.println("invalid amount entered");
        }
        else if(withdrawAmount>balance){
            System.out.println("insufficient balance entered");
        }
        else{
            balance -= withdrawAmount;
            System.out.println("withdraw successful. new balance is " + balance);
        }
    }
}
