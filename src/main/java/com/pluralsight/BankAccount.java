package com.pluralsight;

public abstract class BankAccount implements Valuable {
    //Attributes---------------------------------
    private String name;
    private String accountNumber;
    private double balance;

    //Constructor---------------------------------
    public BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
    }

    //Getters---------------------------------

    //Setters---------------------------------

    //smart getters---------------------------------


}
