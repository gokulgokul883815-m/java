package arays;
import java.util.Scanner;
public class tw {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.print("Enter n : ");
        int n=scan.nextInt();
        int i;
        int [] a=new int[n];

        for(i=0;i<n;i++){
            a[i]=scan.nextInt();
        }
        System.out.print("Enter the array : \n");
        for(i=0;i<n;i++){
         System.out.print(a[i] + " ");
        } System.out.println();
        System.out.print("Enter the target : ");
        int target=scan.nextInt();
        int left =0;
        int right=a.length-1;
        int ans;
        boolean found=false;
        while(left<right){
            int sum=a[left]+a[right];
            if(sum==target){
                System.out.print(a[left] +" "+ a[right]);
                System.out.print("aswer :" +sum);
                found=true;
                left++;right--;
            }
            else if(sum>target){
                right--;
            }
            else{
                left++;
            }
        }
        if(found!=true){
            System.out.print("pair not found !");
        }
    }
}