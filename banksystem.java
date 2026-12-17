package smallpro;
import java.util.Scanner;

public class banksystem {
    static Scanner scan = new Scanner(System.in);
    static double totalbalance;
    static double ibalance;
    static int newpin;
    static int pin;
    static int number;
    static  String name;
    static boolean isrunning = true;


    static {
        pin = newpin;
    }

    public static void main(String[] args) {
        int pin;
        boolean isrunning = true;
        pin=newpin;
        while (isrunning) {
            System.out.print("Enter the pin :");
            pin = scan.nextInt();
           scan.nextLine();

            if (pin == 1127) {
                System.out.println("Password correct 👍❤️");
            } else {
                System.out.println("wrong password 😒🤬1");
                break;
            }
            System.out.print("Enter Your Name : ");
            name = scan.nextLine();

            System.out.print("Enter Your account number :");
            number = scan.nextInt();

            System.out.print("INITIAL BALANCE : ");
            ibalance = scan.nextDouble();
            totalbalance = ibalance;

            while (isrunning) {
                System.out.println("\n");
                System.out.println("================");
                System.out.println("1.Deposit money");
                System.out.println("2.withdraw money");
                System.out.println("3.Check balance");
                System.out.println("4.Calculate interest");
                System.out.println("5.change pin");
                System.out.println("6.display account detail");
                System.out.println("7.loan eligiblity check");
                System.out.println("8.ATM withdraw");
                System.out.println("================");
                int Choice = 0;
                System.out.print("please enter valid option btw 1-9 :");
                Choice = scan.nextInt();
                if (Choice <= 9 && Choice >= 1) {
                    System.out.println(Choice);
                } else {
                    System.out.print("please enter valid option btw 1-9");

                }
                switch (Choice) {
                    case 1 -> deposit(totalbalance);
                    case 2 -> withdrawal(totalbalance);
                    case 3 -> balancecheck(totalbalance);
                    case 4 -> interest(totalbalance);
                    case 5 -> {
                        changepin();
                        pin=newpin;
                    }
                    case 6 -> accountdetails();
                    case 7 -> loancheck(totalbalance);
                    case 8 -> atmwith( totalbalance);

                }

            }
            System.out.println("================");
        }
    }  static void deposit ( double amount){
            System.out.print("Enter the deposit amount :");
            amount = scan.nextDouble();
        totalbalance+= amount;
            System.out.print(totalbalance);
        }
        static void withdrawal ( double amount){
            System.out.println("Enter withdraw amount :");
            amount = scan.nextDouble();
            totalbalance = totalbalance - amount;
            System.out.println(totalbalance);
        }
        static void balancecheck ( double totalbalance){
          System.out.println(totalbalance);
        }
        static void interest ( double percentage){
            double interest;
            int time;
            System.out.print("Enter the interest percent :");
            percentage = scan.nextDouble();
            System.out.print("Enter year :");
            time = scan.nextInt();
            interest = (totalbalance * percentage * time) / 100;
            System.out.println(interest);
            totalbalance = totalbalance - interest;
            System.out.println(totalbalance);
    }
    static void changepin(){
        boolean isrunning=true;

       System.out.print("Enter the old pin numbrt");
       pin=scan.nextInt();
       int oldpin=pin;
        pin=newpin;
        while(isrunning) {
            System.out.print("Enter your old pin :");
            pin=scan.nextInt();
            //scan.nextLine();
            if(pin==oldpin){
                System.out.print("Enter new pin ");
                newpin=scan.nextInt();
                pin= scan.nextInt();

                if(newpin!=oldpin){
                    pin=oldpin;
                }
            }else{
                pin=newpin;
            }  isrunning=false;
           // isrunning=false;
        }
    }static void accountdetails(){
        System.out.printf("Name of the account holder  :" +name+"\n");
        System.out.print("your account number : "+ number+"\n");
        System.out.print("Initaial balance :" + ibalance+"\n");
        System.out.print("total balance :" + totalbalance+"\n");
    }static void  loancheck( double totalbalance){
        int loan;
        int loanamount;
       // System.out.print("Enter the loan amount :");
        //loan=scan.nextInt();
        if(totalbalance>=1000){
            System.out.println("You have eligible for loan 👍");
            System.out.print("Enter how much amount you need! :");
            loanamount=scan.nextInt();
            totalbalance=totalbalance+loanamount;
            System.out.print( totalbalance);
        }else{
            System.out.println("Not eligible for any kind of loan 🤬");
        }
    }static void atmwith( double totalbalance){
        int password;
        int pin=1127;
        double withdraw = 0;

        System.out.print("Enter your password :");
        password=scan.nextInt();
            if (password == pin) {
                System.out.print("you have continue your trancition 😊" + "\n");
                System.out.print("Enter how much amount you want to withdraw :");
                withdraw = scan.nextDouble();
                if(withdraw>=0 && withdraw<=totalbalance) {
                    totalbalance = totalbalance - withdraw;
                }else{
                    System.out.print("Please enter a amount lessthan totalbalance ");
                }
            } else {
                System.out.print("Please Enter valid password 😒");
            }
           System.out.print(totalbalance);
    }
    }
