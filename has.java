package DSA;
import java.util.HashMap;
public class has {
    public static void main(String[] args){
        HashMap<Integer,String> ca=new HashMap<>();
        ca.put(12,"ranjith");
        ca.put(123,"ranjith");
        ca.put(32,"ranjith");
        System.out.print(ca+"\n");
        System.out.print(ca.size()+"\n");
        System.out.print(ca.values()+"\n");
        System.out.print(ca.keySet()+"\n");
        System.out.print(ca.get(123)+"\n");
        System.out.print(ca.containsKey(43)+"\n");
        System.out.print(ca.containsValue("ranjith")+"\n");
        ca.remove(123);
        System.out.print(ca+"\n");
        ca.clear();
        System.out.print(ca+"\n");
        System.out.print(ca.isEmpty());
    }
}
