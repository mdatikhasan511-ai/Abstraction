abstract class BankAccount {
    protected double balance;

    BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    SavingsAccount(double initialBalance, double interestRate) {
        super(initialBalance);
        this.interestRate = interestRate;
    }

    @Override
    void deposit(double amount) {
        balance += amount;
        balance += balance * interestRate / 100;
        System.out.println("Deposited " + amount + " with interest. New balance: " + balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    CurrentAccount(double initialBalance, double overdraftLimit) {
        super(initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Exceeded overdraft limit!");
        }
    }
}

public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(1000, 5);
        BankAccount current = new CurrentAccount(500, 200);

        savings.deposit(500);
        savings.withdraw(200);

        current.deposit(300);
        current.withdraw(900);
    }
}