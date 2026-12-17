package arays;
import java.util.Scanner;
public class bi {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n,i;
        n=scan.nextInt();
        int[]a=new int[n];
        for(i=0;i<n;i++){
            a[i]=scan.nextInt();
        }
        for(i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
        System.out.print("Which element you want to search :");
        int key=scan.nextInt();
        int l=0;
        int h=n-1;
        int f=-1;
        f=-1;
        l=-1;
            while(l<=h) {
                int mid=(l+h)/2;
                if (a[mid] == key) {
                    f = mid;
                    l=mid-1;
                }
                else if (key > a[mid]) {
                    l = mid + 1;
                } else {
                    h = mid - 1;
                }
            }

        while(l<=h) {
            int mid=(l+h)/2;
            if (a[mid] == key) {
                f = mid;
                h=mid+1;
            }
            else if (key > a[mid]) {
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        System.out.print("first occurance :"+f+"\n");
        System.out.print("last occurance :"+l+"\n");
        if(key!=f){
            System.out.print("Element not found :");
        }
    }
}
