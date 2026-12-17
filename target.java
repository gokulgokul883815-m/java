package arays;
import java.util.Scanner;
public class target {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n,m,i,j;
        int tar;
        n=scan.nextInt();
        m=scan.nextInt();
        int [][] a=new int[n][m];
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                a[i][j]=scan.nextInt();
            }
        }
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                System.out.print(a[i][j]+" ");
            } System.out.println();
        }
        int target=scan.nextInt();
        System.out.print(target+"\n");
      i=0;j=m-1;
      boolean found=false;
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
            if(a[i][j]==target){
                System.out.print("element found :\n");
                System.out.print("Rows :"+i+"\n");
                System.out.print("Column :"+j+"\n");
                found=true;
            }
            else if(a[i][j]>target){
                j--;
            }else{
                i++;
            }
        }
        }
        if(!found){
            System.out.print("Element not in the array list :");

        }
    }
}
