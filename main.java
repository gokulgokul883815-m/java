/*
import java.util.Scanner;
public static void main(String[] args){
    Scanner dance = new Scanner(System.in);

    System.out.println("enter your name :");
    String name =dance.nextLine();

    System.out.println("enter your age :");
    int age =dance.nextInt();

    System.out.println("your name is " + name);
    System.out.println("your age is " + age);


    dance.close();
}


import java.util.Scanner;

public static void main(String[] args){
        Scanner value = new Scanner(System.in);

        System.out.print("enter you first name :");
        String name = value.nextLine();

        System.out.print("enter you last name :");
        String lastname = value.nextLine();

        System.out.print("enter you Age :");
        int age = value.nextInt();

        System.out.println("your full name :"+ name + lastname);
        System.out.println("your age is :" + age);


}
*/
import java.util.Scanner;
public static void main(String[] args){
    double sqaure = 0;
    double rectangle = 0;
    double area=0;

    Scanner swap = new Scanner(System.in);

    System.out.println("enter your sqaure :");
    sqaure =swap.nextDouble();

    System.out.println("enter your rectangle :");
    rectangle=swap.nextDouble();

    area= rectangle*sqaure;


    System.out.println("Area is :" + area  +"Cm^2"  );


}
