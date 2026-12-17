package DSA;
import java.util.Scanner;
public class octal {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the first string :");
        String a = scan.nextLine();

        System.out.print("Enter the second string :");
        String b = scan.nextLine();
        int num1 = Integer.parseInt(a,2);
        int num2 = Integer.parseInt(b,2);

        int sum = num1+num2;
        String Octal=Integer.toOctalString(sum);
        System.out.println(Octal);
        scan.close();
    }
}
