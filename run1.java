import java.util.Scanner;
public static void main(String [] args) {
  /*  Scanner scan = new Scanner(System.in);
    String option;
    double greater;
    double kg;
    double lbs;
    System.out.print("Enter the KG :");
    kg=scan.nextDouble();
    System.out.print("Enter the LBS:");
    lbs=scan.nextDouble();
    System.out.print("Choose the one option A/B :");
    scan.nextLine();
    option=scan.nextLine();
    greater=(option.equalsIgnoreCase("a")) ?(kg= lbs*0.453592) : (lbs=kg*2.20492) ;
    System.out.print("The weight of given  (kg/lbs)  : "+greater);
    scan.close();*/

    Scanner scan = new Scanner(System.in);
    double hours;
    double rating;
    String result;
    System.out.print("Enter number of hours working : ");

    hours = scan.nextDouble();
    System.out.print("Enter number of rating gives :");
    rating = scan.nextDouble();

    result = (hours >= 50 && rating >= 8.5) ? "high bonus":(hours>=40) ?"low  bonus": "no bonus";
    System.out.println(result);
}

