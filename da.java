package DSA;
import java.util.Scanner;
public class da {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n;int sum=0;
        System.out.print("Enter the number n:");
        n=scan.nextInt();
        int[] m = new int[n];

        for(int i=0;i<m.length;i++) {
           m[i]=scan.nextInt();
        }
        for(int i=0;i<m.length;i++){
            System.out.println(m[i]);
            sum=sum+m[i];
        }
        System.out.println("Sum of the total :"+sum);
        int min =m[0];
        for(int i=1;i<m.length;i++){

            if(m[i]<min){
              min=m[i];
            }
        }System.out.print(min);


        }
}

