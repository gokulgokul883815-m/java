package arays;
import java.util.Scanner;
public class du {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n;
        n=scan.nextInt();
        int [] a = new int[n];
        int i,j;boolean duplicate;
        for(i=0;i<a.length;i++){
            a[i]=scan.nextInt();
        }
          for(i=0;i<a.length;i++){
              duplicate = false;
              for(j=0;j<i;j++){
                  if(a[i]==a[j]){
                      duplicate = true;
                      break;
                  }
              }
              if(!duplicate){
                    System.out.print(a[i] + " ");
              }
          }

    }
}
