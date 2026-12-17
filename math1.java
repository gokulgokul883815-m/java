import java.util.Scanner;
public static void main(String[] args){
    Scanner math1=new Scanner(System.in);

    double radius;
    double area;
    double circumference;
    double rectangle;
    double length;
    double breadth;
    double rectanglelength;
    double temperature;
    double temperature1;
    double abs;
    double maxtem;
    double mintem;

    System.out.print("Enter the radius : " );
    radius=math1.nextDouble();

    System.out.print("Enter length :");
    length=math1.nextDouble();

    System.out.print("Enter breath :");
    breadth=math1.nextDouble();

    System.out.print("Enter the temperature : ");
    temperature= math1.nextDouble();

    System.out.print("Enter the temperature1 : ");
    temperature1= math1.nextDouble();

    area=Math.PI*Math.pow(radius,2);
    System.out.println("Area :" +area);
    circumference=2*Math.PI*radius;
    System.out.println("Circumference is :" +circumference);

    rectangle=length*breadth;
    System.out.println("Rectangle is :" +rectangle);

    rectanglelength=Math.pow(length,2);
    System.out.println("Value os Rectangle length :" + rectanglelength);

    abs=Math.abs(temperature);
    System.out.println("Absolute Value Tem: "+abs);

    abs=Math.abs(temperature1);
    System.out.println("Absolute Value of Tem 1 : "+abs);

    maxtem=Math.max(temperature,temperature1);
    System.out.println("Maximum temperature is :"+maxtem);

    mintem=Math.min(temperature,temperature1);
    System.out.println("Minimum temperature is :"+mintem);
 }
