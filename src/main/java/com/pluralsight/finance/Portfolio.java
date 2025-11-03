package com.pluralsight.finance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static java.util.Collections.sort;

public class Portfolio {

    private String name;
    private String owner;
    private List<Valuable> assets;

    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
        this.assets = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void add(Valuable asset) {
        assets.add(asset);
    }

    public Valuable getMostValuable() {
        return Collections.max(assets);
    }

    public Valuable getLeastValuable() {
        return Collections.min(assets);
    }

}
