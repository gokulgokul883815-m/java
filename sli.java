package arays;
import java.util.Scanner;
public class sli {
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        int i,n;
        n=scan.nextInt();
        int a[]=new int[n];

        for(i=0;i<a.length;i++){
            a[i]=scan.nextInt();
        }
        for(i=0;i<a.length;i++){
           System.out.print(a[i]+" ");
        } System.out.println();
        System.out.print("Sum of element : ");
        int j=scan.nextInt();
        int sum=0;
        for(i=0;i<j;i++){
            sum+=a[i];
        }
        int max = sum;
        for(i=j;i<n;i++){
            sum=sum+a[i]-a[i-j];
           if(sum>max){
               max=sum;
           }

        } System.out.print(max);
    }
}
