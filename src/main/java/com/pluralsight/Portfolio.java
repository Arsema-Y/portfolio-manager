package com.pluralsight;

import java.util.ArrayList;

public class Portfolio implements Valuable{

    //Attributes---------------------------------
    private String name;
    private String owner;
    private ArrayList<Valuable> assets;

    //Constructor---------------------------------
    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
    }

    //Getters---------------------------------

    //Setters---------------------------------

    //smart getters---------------------------------
    public double add(Valuable asset){
        return 0;
    }

    @Override
    public double getValue() {
        return 0;
    }

    public double getMostValuable(Valuable asset){
        return 0;
    }

    public double getLeastValuable(Valuable asset){
        return 0;
    }

}
