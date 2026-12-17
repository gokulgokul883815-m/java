import java.util.Random;
public static void main(String [] args){
    Random scan=new Random();

   /* int number;
    int number2;int number3;

    number = scan.nextInt(1,10);
    number2 = scan.nextInt(1,10);
    number3 = scan.nextInt(1,10);
    System.out.println("Enter Number 1 :"+number);
    System.out.println("Enter Number 2 :"+number2);
    System.out.println("Enter Number 3 :"+number3);*/

    boolean istail;
    istail=scan.nextBoolean();

    if(istail){
        System.out.print(istail +  " = " +  "This is a tail !  ");
    }else{
        System.out.print(istail + " = " +"THis is head !");
    }
}