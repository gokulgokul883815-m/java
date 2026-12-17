package smallpro;
import java.util.Scanner;
import java.util.Random;
public class diess {
    public static void main(String[] args ){
        Scanner scan=new Scanner(System.in);
        Random ranji=new Random();
        int numofdies;
        int roll = 0;
        int total=0;
        int i;

        System.out.print("Enter number of dies rolled :");
        numofdies= scan.nextInt();

        if(numofdies>0){
            System.out.print("you have choose "+ numofdies + " times");
            for(i=0;i<numofdies;i++){
                roll=ranji.nextInt(1,8);
                thedies(roll);
                System.out.println("you rolled:"+roll);
                total+=roll;
                System.out.print(total+"\n");
            }//System.out.print(roll);
        }else{
            System.out.print("The number can't be negative !");
        }
    }static void thedies(int roll){

       // int roll=0;
        String dies1= """
                 
                 __________
                |          |
                |          |
                |     *    |
                |          |
                |          |
                 ----------
                """;

        String dies2= """
                 
                 __________
                |          |
                |     *    |
                |          |
                |          |
                |     *    |
                 ----------
                """;

        String dies3= """
                 
                 __________
                |     *    |
                |          |
                |     *    |
                |          |
                |     *    |
                 ----------
                """;
        String dies4= """
                 
                 __________
                |          |
                |  *     * |
                |          |
                |          |
                |  *     * |
                 ----------
                """;

        String dies5= """
                 
                 __________
                |  *    *  |
                |          |
                |    *     |
                |          |
                |  *    *  |
                 ----------
                """;

        String dies6= """
                 
                 __________
                | *      * |
                |          |
                | *      * |
                |          |
                | *      * |
                 ----------
                """;

        switch(roll){
            case 1 -> System.out.print(dies1);
            case 2 -> System.out.print(dies2);
            case 3 -> System.out.print(dies3);
            case 4 -> System.out.print(dies4);
            case 5 -> System.out.print(dies5);
            case 6->  System.out.print(dies6);
            default -> System.out.print("invalid "+"\n");
        }
    }
}
