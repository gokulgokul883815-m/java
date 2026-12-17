package DSA;
import java.util.Scanner;
public class array{
    public static void main(String []args){
        Scanner scan =new Scanner(System.in);
        int n,m,i,j;
        n=scan.nextInt();
        m=scan.nextInt();
        int [][]a=new int[n][m];
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                a[i][j]=scan.nextInt();
            }
        }
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
               System.out.print(a[i][j]+" ");
            }System.out.println();
        }
        int t=0,b=n-1,l=0,r=m-1;

        while(t<=b&&l<=r){
            for(j=l;j<=r;j++){
                System.out.print(a[t][j]+" ");
            }
            t++;
            for(i=t;i<=b;i++){
                System.out.print(a[i][r]+" ");
            }
            r--;
            if(t<=b){
                for(j=r;j>=l;j--){
                    System.out.print(a[b][j]+" ");
                }
                b--;
            }
            if(l<=r){
                for(i=b;i>=t;i--){
                    System.out.print(a[i][l]+" ");
                }
                l++;
            }
        }
    }

}