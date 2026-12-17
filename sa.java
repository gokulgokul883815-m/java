package arays;
import java.util.Scanner;
public class sa {
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);
        int n,m,i,j;
        n=scan.nextInt();
        m=scan.nextInt();
        int [][]a=new int[n][m];

        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                a[i][j]= scan.nextInt();
            }
        }
        System.out.print("Array element :"+"\n");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                System.out.print(a[i][j]+" ");
            } System.out.println();
        }
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                System.out.print(a[i][j]+" ");
            }
        }


    }
}
