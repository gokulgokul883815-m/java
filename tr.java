package arays;
import java.util.Scanner;
public class tr {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n,m,i,j;
        n=scan.nextInt();
        m=scan.nextInt();
        int [][]a=new int[n][m];

        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                a[i][j]=scan.nextInt();
            }
        }
        System.out.print("Array element :"+"\n");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                System.out.print(a[i][j] + " ");
            }System.out.println();
        }
        //transpose matrix
        int[][]transpose=new int[m][n];
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
              transpose[j][i]=a[i][j];
            }
        }
        //print transpose matrix
        System.out.print("transpose Array element :"+"\n");
        for(i=0;i<m;i++){
            for(j=0;j<n;j++){
                System.out.print(transpose[i][j]+ " ");
            }
            System.out.println();
        }
        //reverse matrix after the transposee
        for(i=0;i<m;i++){
            int left =0;
            int right=n-1;
            int temp;

            while(left<right){
                temp=transpose[i][left];
                transpose[i][left]=transpose[i][right];
                transpose[i][right]=temp;
                left++;
                right--;
            }
            }
        System.out.print("reverse Array element :"+"\n");
        for(i=0;i<m;i++){
            for(j=0;j<n;j++){
               System.out.print(transpose[i][j]+" ");
            }    System.out.println();
        }

        }
    }

