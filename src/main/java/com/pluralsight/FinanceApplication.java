package com.pluralsight;

import com.pluralsight.finance.*;

public class FinanceApplication {

    public static void main(String[] args) {

        Portfolio myPortfolio = new Portfolio("Jason's got money now that he's been hired", "Jason Li");
        // Houses
        myPortfolio.add(new House(2015, 2200, 4));
        myPortfolio.add(new House(2008, 3100, 5));
        // Gold
        myPortfolio.add(new Gold(3.5));
        myPortfolio.add(new Gold(6.0));
        // Jewelry
        myPortfolio.add(new Jewelry("Diamond Necklace", 18));
        myPortfolio.add(new Jewelry("Wedding Ring", 22));
        // BankAccounts
        myPortfolio.add(new BankAccount("Checking Account", "CH1234", 5400));
        myPortfolio.add(new BankAccount("Savings Account", "SV5678", 22000));
        // CreditCards
        myPortfolio.add(new CreditCard("Visa", "CC7890", 2300));
        myPortfolio.add(new CreditCard("Amex", "CC9988", 7800));

        myPortfolio.getMostValuable();
        myPortfolio.getLeastValuable();
    }

}