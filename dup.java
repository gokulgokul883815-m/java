
package arays;
import java.util.Scanner;

public class dup {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int n;
        n = scan.nextInt();

        int[] a = new int[n];

        for(int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        int size = 0;

        for(int i = 0; i < n; i++) {

            boolean found = false;

            for(int j = 0; j < size; j++) {

                if(a[i] == a[j]) {
                    found = true;
                    break;
                }
            }

            if(!found) {
                a[size] = a[i];
                size++;
            }
        }

        for(int k = 0; k < size; k++) {
            System.out.print(a[k] + " ");
        }
    }
}
