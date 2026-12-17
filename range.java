package DSA;
import java.util.Scanner;
public class range {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n,i;
        n=scan.nextInt();
        int a[]=new int[n];
        for(i=0;i<n;i++){
            a[i]=scan.nextInt();
        }
        for(i=0;i<n;i++){
            System.out.print(a[i]+" ");
        } System.out.println();
        int l=scan.nextInt();
        int  r=scan.nextInt();
        int sum=0;
        for(i=l;i<=r;i++){
           sum=sum+a[i];
        }
        System.out.print(sum);
    }
}
