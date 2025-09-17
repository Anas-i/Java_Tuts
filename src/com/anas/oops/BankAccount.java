package com.anas.oops;

public class BankAccount {

    private long accountNumber;

    private String accountHolder;

    private double balance;

    // Parameterized constructor
    public BankAccount(long accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Default constructor
    BankAccount(){
        accountNumber = 0;
        accountHolder= "Unknown";
        balance = 0.0;
    }

    // Deposit method
    public void deposit(double amount){
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited. New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount){
        balance -= amount;
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn. Remaining Balance: " + balance);
        }
        else if (amount > balance){
            System.out.println("Insufficient balance.");
        }
        else {
            System.out.println("Invalid amount.");
        }
    }

    // Display balance method
    public void displayBalance(){
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
        System.out.println("------------------------");
    }


    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber=" + accountNumber +
                ", accountHolder='" + accountHolder + '\'' +
                ", balance=" + balance +
                '}';
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        acc1.displayBalance();
        acc1.deposit(880);
        acc1.withdraw(1000);
        acc1.displayBalance();

        BankAccount acc3 = new BankAccount( 4485615, "Raj", 1775.5 );
        acc3.displayBalance();
        acc3.deposit(-75);
        acc3.withdraw(300);
        acc3.displayBalance();


        // Using parameterized constructor
        BankAccount acc2 = new BankAccount(1001, "Anas", 5325.50);
        acc2.displayBalance();

        // Testing methods
        acc2.deposit(2000);
        acc2.withdraw(1500);
        acc2.displayBalance();
    }
}
