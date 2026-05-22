package com.pluralsight;

abstract public class FixedAsset implements Valuable {
    //Attributes
    private String name;
    private double marketValue;

    //Constructor-----------------------------


    //Getters---------------------------------
    public String getName() {return name;}

    public double getMarketValue() {return getValue();}

    //Setters---------------------------------
    public void setName(String name) {this.name = name;}

    //smart getters----------------------------


}
