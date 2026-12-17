package basic;

public class studentdetail{
    public static void main(String[] args){
        System.out.printf("%-10s %-10s %-10s %-10s\n","item","Qty","Price","Total");
        System.out.printf("%-10s %-10d %-10.3f %-10.2f\n","pen",2,10.50,21.00);
        System.out.printf("%-10s %-10d %-10.3f %-10.2f\n","Book",5,45.25,226.25);
        System.out.printf("%-10s %-10d %-10.3f %-10.2f\n","pencil",10,3.00,30.00);
        System.out.println("------------------------");
        System.out.printf("%10s %-10.2f","Grand Toatl:",277.25);
    }
}
