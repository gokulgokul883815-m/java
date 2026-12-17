package arays;
import java.util.Scanner;
public class li {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n,i;
        n = scan.nextInt();
        int[] a = new int[n];
        for (i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }
        for (i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.print("Which element you want to search :");
        int key=scan.nextInt();
        int f=-1;
        i=0;
        while(i<n) {
            if (a[i] == key) {
                f = i;
                break;
            }i++;
        }
            if(f!=-1){
                System.out.print("Element found at index :"+i);
            }
            else{
                System.out.print("Element not found:");
            }
        }
    }

