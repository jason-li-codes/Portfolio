package com.pluralsight.finance;

public class Gold extends FixedAsset {

    private double weight;

    public Gold(double weight) {
        super("Gold", weight * 4000);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
        this.marketValue = weight * 4000;
    }

    @Override
    public double getValue() {
        return marketValue;
    }

}