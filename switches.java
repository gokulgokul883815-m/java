import java.util.Scanner;
public static void main(String[] args) {
    enum Week {
        sun, mon, tue, wed, thu, fri, sat
    }

/*if(day.equalsIgnoreCase("sunday")){
    System.out.println("It is a weekend ");
    }else if (day.equalsIgnoreCase("monday")) {
    System.out.println("It is a weekend ");
}else if (day.equalsIgnoreCase("tuesday")) {
    System.out.println("It is a weekend ");
}else if (day.equalsIgnoreCase("wednesday")) {
    System.out.println("It is a weekend ");
}else if (day.equalsIgnoreCase("thursday")) {
    System.out.println("It is a weekend ");
}else if (day.equalsIgnoreCase("friday")) {
    System.out.println("It is a weekend ");
}
else if (day.equals("saturday")){
    System.out.println("It is a weekday");
}else{
    System.out.println( day + " is not a day");
}
    Scanner make=new Scanner(System.in);

   String datatype="";
    System.out.print("Enter the day of week :");

    String day=make.nextLine();

    switch(day){
        case "sunday","satuday" ->{
            System.out.println("weekend");
          //  System.out.println("weekend");
        }

        case  "monday","tuesday" ,"wednesday" , "thursday", "friday" ->
            System.out.println("weekday");
        default->System.out.println(day +" is not a day ");*/
    //  String daytype="";
    Week day = Week.sun;
    String daytype =
            switch (day) {
                case sun, sat ->{
                    System.out.println("party day");
                   yield "weekend";
                }
                case mon, tue, wed, thu, fri ->  "weekday";
            };
    System.out.println(daytype);
}

