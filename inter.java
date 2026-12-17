package ifstatments;
import java.util.Scanner;
public class inter {
    public static void main(String [] args){    //A=p[(1+r/n)^n*t]
        Scanner inter = new Scanner(System.in);

        int principleamount;
        double interest;
        double periodperyear;
        int year;
        double finalamount;

        System.out.print("Principle amount :");
        principleamount=inter.nextInt();

        System.out.print("Interest per year:");
        interest=inter.nextDouble()/100;

        System.out.print("total due per year :");
        periodperyear=inter.nextDouble();

        System.out.printf("Number of year :");
        year=inter.nextInt();

        finalamount = principleamount*Math.pow(1+interest/periodperyear,periodperyear*year);

        System.out.printf("Total amount : %.2f",finalamount);
        inter.close();
    }
}
