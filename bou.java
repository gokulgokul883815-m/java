package arays;
import java.util.Scanner;
public class bou {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n,m,i,j,sum;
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
               System.out.print(a[i][j] + " ");
            }System.out.println();
        }
        sum=0;
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
             if(i==0||j==0 ||i==n-1||j==m-1){
                      sum=sum+a[i][j];
             }
            }
        }
        System.out.print("sum of boundary :"+sum);

    }
}
