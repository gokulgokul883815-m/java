package ifstatments;
import java.util.Scanner;
public class grade {
    public static void main(String[] args){
        Scanner grade=new Scanner(System.in);
        double mark1;
        double mark2;
        double mark3;
        double average;
        System.out.print("Enter mark 1 :");
        mark1=grade.nextDouble();
        System.out.print("Enter mark 2 :");
        mark2=grade.nextDouble();
        System.out.print("Enter mark 3 :");
        mark3=grade.nextDouble();

        average=(mark1+mark2+mark3)/3;
        System.out.print("Average :" +average);
       System.out.print("\n");

        if(average>=80){
            System.out.print("Grade A");
        }else if(average>=60){
            System.out.print("Grade B");
        }
        else if(average>=50) {
            System.out.print("Grade C");
        }else{
            System.out.print("just pass");
        }
    }
}
