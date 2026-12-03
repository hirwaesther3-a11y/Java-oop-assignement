// QUESTION 1: Classes and Objects

class BankAccount {
    String accountNumber;
    String ownerName;
    double balance;

    BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    void printDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Balance: " + balance);
    }
}

public class Question1 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("12345", "John", 50000);

        account.deposit(10000);
        account.withdraw(5000);
        account.printDetails();
    }
}
