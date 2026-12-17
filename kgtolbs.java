/*package ifstatments;
import java.util.Scanner;

public class kgtolbs {
    public static void main(String[] args){
        Scanner scan =new Scanner(System.in);
        int number;
        double LBS;
        double KG;



            System.out.print("please enter the lbs : ");
            LBS= scan.nextDouble();

            KG= LBS*0.453592;
            System.out.printf("KG to the given lbs is :%.2f \n",KG);

            System.out.printf("please enter the KG :");
            KG=scan.nextDouble();

            LBS=KG*2.20462;
            System.out.printf("LBS of the given kg is : %.2f ",LBS);

/*    LBS=KG*2.20462;
    System.out.print("LBS of the given kg is ");

        KG= LBS*0.453592;
        System.out.print("KG to the given lbs is :");
    }
}
*/

import java.util.Scanner;
public static void main(String[] args){
    Scanner scan=new Scanner(System.in);

    String email;
    String username;
    String domain;

    System.out.print("Enter your email :");
    email=scan.nextLine();
    username=email.substring(0, email.indexOf("@"));
    domain=email.substring(email.indexOf("@"),2);
    scan.close();
}
