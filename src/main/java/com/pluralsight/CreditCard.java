package com.pluralsight;

public class CreditCard extends BankAccount {

    //Attributes---------------------------------
    private double charge;
    private double pay;


    //Constructor---------------------------------
    public CreditCard(String name, String accountNumber, double balance) {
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
