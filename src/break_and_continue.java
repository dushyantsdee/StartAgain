//public class break_and_continue {
  //  public static void main(String[] args) {
     //   System.out.println("break example");
       // for (int i=0; i>=0; i++){
            //System.out.println(i);
            //System.out.println("still loop running");
            //if(i==10){
              //  break;


          //  }

        //}
      //  System.out.println("loop is stop because of break");//


    //}
//}
    public class break_and_continue {
        public static void main(String[] args){
            System.out.println("example of continue");
            for(int i=1; i<=10; i++){
                System.out.println("loops still running");
                if(i==2){
                    System.out.println("loop stop only continue for 2");
                    continue;
                }
                System.out.println(i);

            }

        }
    }

