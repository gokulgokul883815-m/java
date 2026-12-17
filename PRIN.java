package basic;

import static javax.print.attribute.standard.MediaSizeName.A;

public class PRIN{
    public static void main(String[] args){
       System.out.printf("%-5s %-5d%-5s\n","A",18,"apple");
       System.out.printf("%-5s %-5d %-5s \n","B" ,12 , "apple");
       System.out.printf("%-5s %-5d","total",30);

    }
}