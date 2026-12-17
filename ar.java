package arays;
import java.util.Scanner;
public class ar {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n,m;
        n= sc.nextInt();
        m= sc.nextInt();
        int [][]ar = new int[n][m];
        int i,j;
        int sum=0;
        int max=0;


        System.out.println("Enter the array elements :");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
              ar[i][j]=sc.nextInt();
            }
        }
        System.out.println("array elements :");
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
               System.out.print(ar[i][j] + " ");
            }
            System.out.print("\n");
        }
        ar[0][0]=max;
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
               if(ar[i][j]>max){
                   max=ar[i][j];
               }
            }
        } System.out.print("Largest element in the array :"+max);

        /*
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                if(i==j){
                    sum=sum+ar[i][j];
                }
            }
        } System.out.println("primary diagnal sum : "+sum);
        sum=0;
        for(i=0;i<Math.min(n,m);i++){
                    sum=sum+ar[i][m-1-i];
        } System.out.println("second diagnal sum : "+sum);
        */

    }
}
