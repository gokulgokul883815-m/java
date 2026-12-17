package loooop;
import java.util.Scanner;
public class whileloop {
    public static void main(String args[]) {
       /* String name="";
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your name :");
        name=scan.nextLine();

        while(!name.equalsIgnoreCase("Q")){
            System.out.print("please pick the letter q :\n");
            System.out.print("Enter your name :");
            name=scan.nextLine();
        }
        System.out.println("hey commender " + name);
       */
        int i=0;
        while(i<=999){
            i++;
            if(i%3==0 && i%5!=0) {
                if(i%2==0){
                    System.out.println(i);
                }
            }
        }
    }
}

