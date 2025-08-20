import  java.util.Scanner;
public class find_charcter_swich {
    public static void main(String[] args)
    { Scanner sc=new Scanner(System.in);
        System.out.println("give me a name for knowing his/him character:");
        String name=sc.nextLine();

        switch(name){
            case "dushyant":
                System.out.println("he loves sakshi more than himself:");
                break;
            case "sakshi":
                System.out.println("she loves dushyant more than herself:");
                break;
            default:
                    System.out.println("both are made for each other:");
        }
        sc.close();
    }
}

