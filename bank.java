package examples;
import java.util.Scanner;

public class bank {
    public static void main(String[] args ){
        Scanner scan=new Scanner(System.in);
        double balance;
        double withrawal;
        double remain;
        System.out.print("Enter Balance : ");
        balance=scan.nextDouble();

        System.out.print("Enter The withrawal Amount : ");
        withrawal =scan.nextDouble();

        remain=balance-withrawal;
       // System.out.print("Remaining balance : "+ remain);
        if(balance>=withrawal){
            System.out.print("Remaining balance : "+ remain);
        }else if(balance<=withrawal){
             System.out.print("insufficient balance :");
        }
    }
}
