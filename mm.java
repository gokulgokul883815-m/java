import java.util.Arrays;
public static void main(String [] args){
    Scanner scan=new Scanner(System.in);
    String[] names;
    int size;
    System.out.print("enter the size whoud you want :");
    size=scan.nextInt();
    scan.nextLine();
    names=new String[size];
    for(int i =0;i<names.length;i++){
        System.out.print("Enter the Names :");
        names[i]=scan.nextLine();

    }
    Arrays.sort(names);
    Arrays.fill(names ,"apple");
    for(String name:names){
    System.out.println(name);
    }
}
