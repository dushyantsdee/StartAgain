import java.util.Scanner;
public class Clothing_Suggestion {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("tell about weather");
        String weather = sc.nextLine();

        if(weather.equalsIgnoreCase("sunny")) {
            System.out.println("wear sunglasses and light clothes.");
        }
            else if(weather.equalsIgnoreCase("rainy")) {
            System.out.println("take an umbrella and wear a raincoat.");
        }
            else if(weather.equalsIgnoreCase("cold")){
                System.out.println("wear a coat and keep warm.");
        }
            else{
                System.out.println("weather unknown wear comfortably.");
        }



    }
}
