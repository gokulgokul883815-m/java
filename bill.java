package variables;
import java.util.Scanner;

public class bill {
    public static void main(String[] args){

        String name ;
        String item1;
        int quantity;
        int price ;
        double total1;
        String item2;

        double total2;
        double subtotal;
        double discount;

        double GST;
        double gstamount;
        double FinalAmount;
        Scanner bill=new Scanner(System.in);

        System.out.println("====SUPER MARKET====");

        System.out.print("Customer :");
        name=bill.nextLine();

        System.out.print("Item 1 :");
        item1=bill.nextLine();

        System.out.print("Qty :");
        quantity=bill.nextInt();

        System.out.print("Price :");
        price=bill.nextInt();

        total1=quantity*price;
        System.out.println("Total :" +total1);


        System.out.print("Item 2 :");
        item2=bill.nextLine();
        bill.nextLine();

        System.out.print("Qty :");
        quantity=bill.nextInt();
        bill.nextLine();

        System.out.print("Price  :");
        price=bill.nextInt();

        total2=quantity*price;
        System.out.println("Total :" +total2);


        subtotal=total1+total2;
    System.out.print("subtotal : "+subtotal+ "\n");


    double lastdisc = 0;

    if(subtotal>=5000){
        lastdisc=subtotal*20/100;
        System.out.println("discount :" +lastdisc);
    }
    else if(subtotal>=3000){
        lastdisc=subtotal*10/100;
        System.out.println("discount :" +lastdisc);
    }else{
        System.out.println("no discount");
    }

    double subtotal2;

    subtotal2=subtotal-lastdisc;



   //afterdiscamount=subtotal-discount;

    System.out.print("GST :");
    GST=bill.nextDouble();

    gstamount=subtotal*GST/100;
    System.out.println("GST % :" + gstamount);

    FinalAmount=subtotal2+gstamount;

    System.out.println("Final Amount :"+ FinalAmount);

    }
}
