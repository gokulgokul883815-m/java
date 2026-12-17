package DSA;
public class lo {

    int age;
    void lo(int a){
      this.age=a;
        System.out.println(this.age);
        System.out.println("RANJITH");
    }
    void lo(int a,int b){
     this.lo(a);
        System.out.println(a+b);
    }
    void lo(int a,int b,int c){
        System.out.println(a+b+c);
    }

    public static void main(String[] args){
        lo load = new lo();
        load.lo(50);
        load.lo(6,7);
        load.lo(12,3,7);
    }
}
