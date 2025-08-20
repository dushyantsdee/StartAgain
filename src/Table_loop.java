import java.util.Scanner;
public class Table_loop {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("put any number");
        int num=sc.nextInt();

        System.out.println("table of" +num);
        for(int i=1;i<=10;i++){
            System.out.println(num+" x "+ i +" = "+ num*i);
        }
        sc.close();
    }
}
