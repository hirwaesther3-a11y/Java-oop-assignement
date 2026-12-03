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
// QUESTION 1 (a): Difference between a class and an object
//
// A class is a blueprint or template used to create objects. For example,
// BankAccount is a class that defines the properties and behaviors of
// a bank account, such as account number, owner name, balance, deposit,
// and withdrawal.
//
// An object is an actual instance of a class. For example, a bank
// account belonging to John with account number 12345 and a balance
// of 50,000 is an object created from the BankAccount class.
//
// In simple terms, a class is the blueprint, while an object is the
// actual thing created using that blueprint.
