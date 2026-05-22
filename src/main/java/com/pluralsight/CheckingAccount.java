package com.pluralsight;

public class CheckingAccount extends BankAccount{

    //Attributes---------------------------------
    private double deposit;
    private double withdraw;

    //Constructor---------------------------------
    public CheckingAccount(String name, String accountNumber, double balance) {
        super(name, accountNumber, balance);
    }

    //Getters---------------------------------

    //Setters---------------------------------

    //smart getters---------------------------------
    @Override
    public double getValue() {
        return 0;
    }
}
