import java.util.Scanner;
public class multiplication_loop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number to print its table.");
        int num = sc.nextInt();
        System.out.println("Multiplication table of "+num+".");
        for(int i=1;i<=10;i++){
            System.out.println(num+ " X "+i+" = " + (num * i));

        }
        sc.close();
    }
}
