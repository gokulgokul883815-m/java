package stacck;
import java.util.Stack;
public class ds {
    public static void main(String[] args){
        Stack<Integer>ca=new Stack<>();
        ca.push(25);
        ca.push(21);
        ca.push(342);
        ca.push(24);
        ca.pop();
        System.out.print(ca+"\n");
        System.out.print(ca.peek()+"\n");
        System.out.print(ca.size()+"\n");
        System.out.print(ca.isEmpty()+"\n");

    }
}
