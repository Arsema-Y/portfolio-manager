package com.pluralsight;

public class Jewlery extends FixedAsset implements Valuable{
    //Attributes---------------------------------
    private double carat;


    //Constructor---------------------------------

    public Jewlery(String name, double carat) {

        this.carat = carat;
    }


    //Getters---------------------------------
    public double getCarat() {return carat;}

    //Setters---------------------------------
    public void setCarat(double carat) {this.carat = carat;}

    //smart getters---------------------------------
    static public double calculateValue(double karat){
        return karat * 100;
    }

    @Override
    public double getValue(){
        return calculateValue(carat);
    }

}
