package com.pluralsight;

public class Jewlery extends FixedAsset implements Valuable{
    //Attributes---------------------------------
    private double karat;


    //Constructor---------------------------------

    public Jewlery(String name, double karat) {

        this.karat = karat;
    }


    //Getters---------------------------------
    public double getKarat() {return karat;}

    //Setters---------------------------------
    public void setKarat(double karat) {this.karat = karat;}

    //smart getters---------------------------------
    static public double calculateValue(double karat){
        return karat * 100;
    }

    @Override
    public double getValue(){
        return calculateValue(karat);
    }

}
