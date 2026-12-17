package DSA;
import java.util.Scanner;
public class pre {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int m; int i;
        m=scan.nextInt();
        int a[]=new int[m];
        for(i=0;i<m;i++){
           a[i]=scan.nextInt();
        }
        for(i=0;i<m;i++){
           System.out.print(a[i]+" ");
        }   System.out.println();
        int n=a.length;
        int p[]=new int[n];

        p[0]=a[0];
        for(i=1;i<n;i++){
            p[i]=p[i-1]+a[i];
        }
        for(i=0;i<n;i++){
           System.out.print(p[i]+" ");
        }
    }
}
