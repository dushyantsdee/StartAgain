import java.util.Scanner;
public class envenSum_loop_if {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the limit");
        int limit=sc.nextInt();
       // int sum = 0;
        for(int i=1;i<=limit;i++){
            if(i%2==0){
               // sum += i;
                System.out.println(i);

            }

        }
       // System.out.println("sum of even numbers 1 to " +limit+ " is " +sum);
        sc.close();
    }
 }