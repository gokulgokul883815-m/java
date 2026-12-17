package variables;
import java.util.Scanner;

public class chat {
    public static void main(String[] args){
        double maths = 50;
        double physics = 60;
        double chemistry = 70;
        double total = 0;
        double average=0;
        double result=0;


        System.out.println("=======Student Report=======");

        Scanner sem = new Scanner(System.in);
        System.out.print("Name :");
        String name =sem.nextLine();

        System.out.print("Age :");
        String age =sem.nextLine();

      //  System.out.print("Total :");
        total = maths+physics+chemistry;
        System.out.print("Total :" + total);
        sem.nextLine();


     //   System.out.print("Average :");
        average=total/3;
        System.out.print("Average :"+ average);
        sem.nextLine();

    boolean hosteller=true;
    boolean nonhosteller=false;
    boolean notstudent=false;

    if(hosteller){
        System.out.println("Hosteller :" + hosteller);
    }else{
        System.out.println("Hosteller :" + nonhosteller);
    }
    if(average>=50) {
        System.out.print("Result :");
        System.out.print("pass");
    }else{
        System.out.println("fail");
    }

sem.close();
    }
}
