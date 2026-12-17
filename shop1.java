package variables;
import java.util.Scanner;
public class shop1 {
    public static void main(String[] args){
        Scanner shop = new Scanner(System.in);

        String item1;
        String item2;
        String item3;
        int price1;
        int price2;
        int price3;
        int quantity1;
        int quantity2;
        int quantity3;

        int total1;
        int total2;
        int total3;
        int Total;

        double price;
        double GST;
        double GSTamount;
        int total=0;
        double finaltotal;

        System.out.print("Your first buy:");
        item1=shop.nextLine();


        System.out.print("Your second buy :");
        item2=shop.nextLine();


        System.out.print("your third buy :");
        item3=shop.nextLine();

        System.out.print("quatity of"+item1 + "is :");
        quantity1=shop.nextInt();

        System.out.print("quatity of"+item2 + "is :");
        quantity2=shop.nextInt();

        System.out.print("quatity of"+item3 + "is :");
        quantity3=shop.nextInt();


        System.out.print("price of the  " + item1 + " is :");
        price1=shop.nextInt();

        System.out.print("price of the " + item2 + " is :");
        price2=shop.nextInt();

        System.out.print("price of the " + item3 + " is :");
        price3=shop.nextInt();

      /*  System.out.println("Total amout of item1 :" + quantity1*price1);
        System.out.println("Total amout of item2 :" + quantity2*price2);
        System.out.println("Total amout of item3 :" + quantity3*price3);*/

        total1=quantity1*price1;
        total2=quantity2*price2;
        total3=quantity3*price3;
        Total = total1+total2+total3;

        System.out.println(Total);

       System.out.print("GST %:");
       GST=shop.nextDouble();
       GSTamount=Total*GST/100;
     System.out.println("GST amount : " +GSTamount);

       finaltotal=Total+GSTamount;
       System.out.print("TOTAL :" +finaltotal);




    }
}
