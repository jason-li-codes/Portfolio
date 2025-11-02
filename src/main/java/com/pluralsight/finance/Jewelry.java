package com.pluralsight.finance;

public class Jewelry extends FixedAsset {

    private double karat;

    public Jewelry(String name, double karat) {
        super(name, karat * 4500);
    }

    public double getKarat() {
        return karat;
    }

    @Override
    public double getValue() {
        return marketValue;
    }

}