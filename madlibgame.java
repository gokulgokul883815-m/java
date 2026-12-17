package variables;
import java.util.Scanner;
public class madlibgame {
       public static void main(String[] args){

         //  Scanner scan = new Scanner(System.in);

           String noun1;
           String adjective1;
           String noun2;
           String verb1;
           String adjective2;
           String verb2;

           Scanner scan = new Scanner(System.in);

           System.out.print("enter an noun1(person) :");
           noun1 = scan.nextLine();

           System.out.print("enter an adjective1(describe) :");
           adjective1 = scan.nextLine();

           System.out.print("eneter an  noun2(person) :");
           noun2 = scan.nextLine();

           System.out.print("eneter an  verb1(act) :");
           verb1 = scan.nextLine();

           System.out.print("enter an adjective2(describe) :");
           adjective2 = scan.nextLine();

           System.out.print("eneter an  verb2(act) :");
           verb2 = scan.nextLine();



           System.out.println(noun1 + " is studing\n" + noun2 +" is playing");
           System.out.println("someone is playing " +noun2 + " watching");
           System.out.println(noun2 + " is studing" +noun1 + "  helping");
           System.out.println(noun1+  " is " + verb1);
           System.out.println("every one is listning" + "  but "+noun2 + " is leave");
           System.out.println(noun2+ "  " + verb2);


           scan.close();

       }
}
