import java.util.Scanner;
public class one_to_hundred_loop {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("one to hundred numbers");
        int num = sc.nextInt();

        for(int i=num;i<=100;i++){
            System.out.println(i);
        }
        sc.close();
    }
}
