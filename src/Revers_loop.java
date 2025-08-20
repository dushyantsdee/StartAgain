import java.util.Scanner;
public class Revers_loop {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number to revers");
        int num=sc.nextInt();
        for(int i=num;i>0;i--){
            System.out.println(i);
        }
        sc.close();
    }
}
