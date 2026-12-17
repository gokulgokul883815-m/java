import java.util.Scanner;
public static void main(String[] args){
    Scanner make=new Scanner(System.in);

     System.out.println("Enter the price");
     double price=make.nextDouble();

    System.out.println("Enter the number of item");
    int item=make.nextInt();


    System.out.println("Enter the discount amount");
    int discount=make.nextInt();

    System.out.println("enter the GST percentage");

    double gstpercentage=make.nextDouble();

    double total= item*price;

    double afterdiscount=total-discount*item;

    double gstamount=(afterdiscount*gstpercentage)/100;

    double finalamount=afterdiscount+gstamount;


    System.out.println("Total amount :"+ total);
    System.out.println("Gst percentage :" + gstpercentage);
    System.out.println("Total gst amount : " +gstamount);
    System.out.println("after discount the amount is :" + afterdiscount);
    System.out.println("final amount is " + finalamount);
}