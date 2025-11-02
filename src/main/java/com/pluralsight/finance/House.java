package com.pluralsight.finance;

public class House extends FixedAsset {

    private final int yearBuilt;
    private final int squareFeet;
    private final int numOfBedrooms;

    public House(int yearBuilt, int squareFeet, int numOfBedrooms) {
        super("House", ((squareFeet * 120) + (numOfBedrooms * 10000)) - ((2025 - yearBuilt) * 1000));
        this.yearBuilt = yearBuilt;
        this.squareFeet = squareFeet;
        this.numOfBedrooms = numOfBedrooms;
    }

    public int getYearBuilt() {
        return yearBuilt;
    }

    public int getSquareFeet() {
        return squareFeet;
    }

    public int getNumOfBedrooms() {
        return numOfBedrooms;
    }

    @Override
    public double getValue() {
        return marketValue;
    }

}