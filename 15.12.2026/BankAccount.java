
import java.util.Scanner;
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;
    BankAccount(int accountNumber, String holderName,
                double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    BankAccount(BankAccount b) {
        this.accountNumber = b.accountNumber;
        this.holderName = b.holderName;
        this.balance = b.balance;
    }
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;
    SavingsAccount(BankAccount b, double interestRate,
                   double minimumBalance) {
        super(b);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful!");
            System.out.println("Remaining Balance: " + balance);
        }
        else {
            System.out.println("Withdrawal Rejected!");
            System.out.println("Minimum Balance Rule Violated.");
        }
    }
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Credited: " + interest);
        System.out.println("Updated Balance: " + balance);
    }
    void displaySavings() {
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Existing Bank Account Details:");
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();
        BankAccount b = new BankAccount(accNo, name, balance);
        System.out.print("Enter Interest Rate: ");
        double rate = sc.nextDouble();
        System.out.print("Enter Minimum Balance: ");
        double min = sc.nextDouble();
        SavingsAccount s = new SavingsAccount(b, rate, min);
        System.out.println("\nSavings Account Details:");
        s.displaySavings();
        System.out.print("\nEnter Successful Withdrawal Amount: ");
        double amount1 = sc.nextDouble();
        s.withdraw(amount1);
        System.out.print("\nEnter Rejected Withdrawal Amount: ");
        double amount2 = sc.nextDouble();
        s.withdraw(amount2);
        System.out.println("\nCredit Interest:");
        s.creditInterest();
        System.out.println("\nFinal Account Details:");
        s.displaySavings();

        sc.close();
    }
}
