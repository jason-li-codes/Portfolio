package com.pluralsight.finance;

public interface Valuable extends Comparable<Valuable> {

    double getValue();

    @Override
    default int compareTo(Valuable v) {
        return Double.compare(getValue(), v.getValue());
    }

}
