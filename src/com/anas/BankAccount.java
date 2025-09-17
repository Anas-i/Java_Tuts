package com.anas;

public class BankAccount {
    private long accountNumber;
    private String accountHolderName;
    private double accountBalance;

    public BankAccount(String accountHolderName, long accountNumber) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
    }

    public void depositMoney(double money){
        if (money <= 0){
            System.out.println("Invalid deposit amount.");
        }
        else {
            accountBalance += money;
            System.out.print("Money deposited succesfully! ");
        }
        System.out.printf("Your account balance is: %.2f%n" , accountBalance);
    }


    public void withdrawMoney(double money){
        if (money <= 0) {
            System.out.println("Invalid withdrawal amount.");
        }
        else if (money > accountBalance){
            System.out.println("Withdrawn amount exceeds current Account balance.");
            money = accountBalance;
            accountBalance =0;
        }
        else {
            accountBalance -= money;
            System.out.print("Money withdrawn successfully! ");
        }
        System.out.printf("Your account balance is: %.2f%n" , accountBalance);
    }
}
