import java.util.Scanner;
public class countdown_loop {
    public static void main(String[] argss){
        Scanner sc = new Scanner(System.in);
        System.out.println("enteer the number for contdown");
                int num = sc.nextInt();
        System.out.println("the countdown strat from" +num+ ":");
        for(int i=num-1; i>=1; i--){
            System.out.println(i);
        }
        sc.close();
    }
}
