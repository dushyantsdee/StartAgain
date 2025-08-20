import java.util.Scanner;
public class Nnumbers_sum_loop {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("how many numbers should be added:");
        int count=sc.nextInt();

        int sum=0;
        for(int i=1; i <=count; i++){
            System.out.println("put the number"+i+" : ");
            int num=sc.nextInt();
            sum+=num; // sum = sum+num
        }
        System.out.println("the sum of total numbers are "+ sum);

        sc.close();
    }

}
