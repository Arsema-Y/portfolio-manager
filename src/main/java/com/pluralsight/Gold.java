package com.pluralsight;

public class Gold extends FixedAsset implements Valuable {
    //Attributes---------------------------------
    private double weight;

    //Constructor---------------------------------

    public Gold(String name, double weight) {

        this.weight = weight;
    }


    //Getters---------------------------------
    public double getWeight() {return weight;}

    //Setters---------------------------------
    public void setWeight(double weight) {this.weight = weight;}

    //smart getters---------------------------------
    static public double calculateValue(double weight){
        return weight * 135;
    }

    @Override
    public double getValue() {
        return calculateValue(weight);
    }

}
