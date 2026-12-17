package loooop;
import java.util.Random;
import java.util.Scanner;
public class numgame {
    public static void main(String[] args){
        int random=0;
        int Guess;
        int attempts=0;
        Scanner scan = new Scanner(System.in);
        Random ran = new Random();
        random=ran.nextInt(10,10000);
        System.out.println("Random was selected :\n");
        System.out.println("Guess the random number :");
        //System.out.print(random);
        do{
            //System.out.println("Random was selected :");
          //  System.out.println("Guess the random number :");
            Guess=scan.nextInt();
            attempts++;
            if(Guess>random){
                System.out.println("Guess was too high ! try again ");
            }else if (Guess<random){
                System.out.println("Guess was too low ! try again ");
            }else{
                System.out.println("You are correct ");
            }

           // System.out.print(attempts);

        }while(Guess!=random);
        System.out.print(attempts+" attempts"+"\n");
        System.out.println("You are won the Guessing game ");
    }
}
