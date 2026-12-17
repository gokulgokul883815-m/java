public class Q2_BankAccountManagement {
    static double annualInterestRate = 6.0;

    int accountNumber;
    double balance;

    Q2_BankAccountManagement(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setInterestRate(double newRate) {
        annualInterestRate = newRate;
    }

    static double calculateInterest(double amount) {
        return amount * annualInterestRate / 100.0;
    }

    void display() {
        System.out.printf("Account: %d, Balance: Rs. %.2f, Interest at %.2f%%: Rs. %.2f%n",
                accountNumber, balance, annualInterestRate, calculateInterest(balance));
    }

    public static void main(String[] args) {
        Q2_BankAccountManagement a1 = new Q2_BankAccountManagement(5001, 10000);
        Q2_BankAccountManagement a2 = new Q2_BankAccountManagement(5002, 25000);

        System.out.println("Before rate revision:");
        a1.display();
        a2.display();

        setInterestRate(7.5);

        System.out.println("\\nAfter rate revision:");
        a1.display();
        a2.display();

        System.out.printf("Interest for Rs. 5000 without an account object: Rs. %.2f%n",
                calculateInterest(5000));
    }
}
