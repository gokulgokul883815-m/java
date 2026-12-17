package ifstatments;
import java.util.Scanner;

public class andornot {
    public static void main(String args[]){
        int cash;
        double salary;
        Scanner make=new Scanner(System.in);
        System.out.print("Enter the cash amount :");
        cash=make.nextInt();
        System.out.print("Enter your salary :");
        salary=make.nextDouble();
        if(cash>=3000 && cash<=8000){
            System.out.print("your this month expense is enough ");
        }else if(cash>=3000 || cash<=8000 && salary>=20000){
            System.out.print("your this month expense is enough \n");
            System.out.print("This month salary is in hand \n");
        }else if (cash<=500 || salary<=10000)
        {
            System.out.print("we are beggers");
        }
    }
}
