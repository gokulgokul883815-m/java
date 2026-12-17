package examples;
import java.util.Scanner;
public class electricity {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = "ranjith";
        int password = 1234;
        //  double bill1;
     //   double bill2;
       // double bill3;
        System.out.print("Enter customer name :");
        name = scan.nextLine();

        System.out.print("Enter your password :");
        password = scan.nextInt();

        if(name.equalsIgnoreCase("ranjith") && password == 1234){
            System.out.print("login successfully :");
    } else{
            System.out.print("please enter valid name and password");
        }
    }
    }

