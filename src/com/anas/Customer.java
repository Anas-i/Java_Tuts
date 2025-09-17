package com.anas;

public class Customer {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Anas" , 228222311);
        account.depositMoney(-25);
        account.withdrawMoney(-50);
    }
}
