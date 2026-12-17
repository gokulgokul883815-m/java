package DSA;
import java.util.Scanner;
public class large {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int i,n;
        n=scan.nextInt();
        int [] a = new int[n];

        for(i=0;i<a.length;i++){
            a[i]=scan.nextInt();

        }
        int min=Integer.MAX_VALUE;
        int sec=Integer.MAX_VALUE;
        int thi=Integer.MAX_VALUE;
        int four=Integer.MAX_VALUE;
        for(i=0;i<a.length;i++){
            System.out.println(a[i]);

            if(a[i]<min){
                four=thi;
                thi=sec;
                sec=min;
                min=a[i];
            }else if(a[i]>min&& a[i]<sec){
                four=thi;
                thi=sec;
                sec=a[i];
            }else if(a[i]>sec&&a[i]<thi){
                four=thi;
                thi=a[i];
            }else if(a[i]>thi&&a[i]<four){
                four=a[i];
            }


        } System.out.println(four);
        

    }
}
