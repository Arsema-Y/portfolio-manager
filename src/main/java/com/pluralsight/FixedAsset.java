package com.pluralsight;

public abstract class FixedAsset {
    //Attributes
    private String name;
    private double marketValue;

    //Constructor

    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }
}
