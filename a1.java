package arays;
import java.util.Arrays;
import java.util.Scanner;
public class a1 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n,m,i,j;
        n=scan.nextInt();
        m=scan.nextInt();
        int a[][]=new int[n][m];
        for(i=0;i<n;i++){
            for(j=0;j<m;j++){
                a[i][j]=scan.nextInt();
            }
        }

        System.out.println(Arrays.deepToString(a));

       /*   for(i=0;i<n;i++) {
            a[i] = scan.nextInt();
        }
       System.out.print(Arrays.toString(a); == give the array in readable format;

    Arrays.sort(a);
    System.out.print(Arrays.toString(a); == give the array in acending order;

    int result =Arrays.binarySearch(a,any array value)
     System.out.print(result);== give the array index value;

    System.out.print(Arrays.equals(a,b)); == check the given two arrays equal or not

    Arrays.fill(a,23);
    System.out.print(Arrays.toString(a));== fill all array element with the given value

    int b[] = Arrays.copyOfRange(a,1,3);
        System.out.print(Arrays.toString(b));

    */
    }
}
