package arays;
import java.util.Scanner;
public class re{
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
        int l=0,r=n-1;
        while(l<r){
            int temp = a[l];
            a[l]=a[r];
            a[r]=temp;
            l++;
            r--;
        }
        System.out.print("Reverse array :\n");
        for(i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
    }
}
