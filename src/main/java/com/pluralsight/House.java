package com.pluralsight;

import java.time.LocalDateTime;

public class House extends FixedAsset implements Valuable {
    //Attributes---------------------------------

    private int yearBuilt;
    private int sqft;
    private int bedrooms;
    private int condition;

    //Constructor---------------------------------

    public House(String name, double marketValue, int yearBuilt, int sqft, int bedrooms, int condition) {

        this.yearBuilt = yearBuilt;
        this.sqft = sqft;
        this.bedrooms = bedrooms;
        this.condition = condition;
    }

    //Getters---------------------------------

    public int getYearBuilt() {return yearBuilt;}

    public int getSqft() {return sqft;}

    public int getBedrooms() {return bedrooms;}

    public int getCondition() {return condition;}


    //Setters---------------------------------


    public void setYearBuilt(int yearBuilt) {this.yearBuilt = yearBuilt;}

    public void setSqft(int sqft) {this.sqft = sqft;}

    public void setBedrooms(int bedrooms) {this.bedrooms = bedrooms;}

    public void setCondition(int condition) {this.condition = condition;}

    //smart getters---------------------------------


    @Override
    public double getValue() {
        int currentYear = LocalDateTime.now().getYear();
        double depreciation = (currentYear - yearBuilt) *- 1000;
        double bedroomValue = (25_000 * bedrooms);
        double sqftValue =
                switch(condition){
                    case 1 ->   200;
                    case 2 ->   150;
                    case 3 ->   100;
                    case 4 ->   50;
                    default ->  0;
                };

        double marketValue = depreciation + bedroomValue + sqftValue;

        return marketValue;
    }


}
