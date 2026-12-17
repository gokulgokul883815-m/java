package arays;
import java.util.Scanner;
public class addi{
    public static void main(String []args){
        Scanner scan=new Scanner(System.in);
        int n,m,i,j;
        n=scan.nextInt();
        m=scan.nextInt();
        int [][] a=new int[n][m];
        int [][] b=new int[n][m];
        int [][] c=new int[n][m];
        System.out.print("A matrix input"+"\n");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                a[i][j]=scan.nextInt();
            }
        }
        System.out.print("B matrix input"+"\n");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                b[i][j]=scan.nextInt();
            }
        }
        System.out.print("A Array"+"\n");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
               System.out.print(a[i][j]+" ");
            } System.out.println();
        }
        System.out.print("B Array"+"\n");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                System.out.print(b[i][j]+" ");

            } System.out.println();
        }
       System.out.print("A*B :"+"\n");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                c[i][j]=a[i][j]*b[i][j];
            }  
        }

        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
               System.out.print(c[i][j]+" ");
            }System.out.println();
        }

    }
}
