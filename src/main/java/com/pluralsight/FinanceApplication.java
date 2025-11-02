package com.pluralsight;

import com.pluralsight.finance.*;

public class FinanceApplication {

    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("123", "Brocco", 12500);
        Valuable account2 = new BankAccount("456", "Bron", 1500);

        // try to deposit money into both accounts
        account1.deposit(100);
        ((BankAccount) account2).deposit(100);
        // deposit method will only work on Valuable interface if it is downcast as BankAccount
    }

}