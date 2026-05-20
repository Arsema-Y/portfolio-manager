package com.pluralsight;

import java.time.LocalDateTime;

public class House extends FixedAsset implements Valuable {
    //Attributes---------------------------------
    private LocalDateTime currentDate;
    private int yearBuilt;
    private int sqft;
    private int bedrooms;
    private int condition;

    //Constructor---------------------------------

    public House(String name, double marketValue, int yearBuilt, int sqft, int bedrooms, int condition) {
        super(name, getValue());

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

    public double calculateValue(){

    }

    @Override
    public double getValue() {
        return
                switch(condition){
                    case 1 ->   (((currentDate.getYear() - yearBuilt) *- 1000) + (200 * sqft) + (25_000 * bedrooms));
                    case 2 ->   (((currentDate.getYear() - yearBuilt) *- 1000) + (150 * sqft) + (25_000 * bedrooms));
                    case 3 ->   (((currentDate.getYear() - yearBuilt) *- 1000) + (100 * sqft) + (25_000 * bedrooms));
                    case 4 ->   (((currentDate.getYear() - yearBuilt) *- 1000) + (50 * sqft) + (25_000 * bedrooms));
                    default ->  0;
                };
    }


}