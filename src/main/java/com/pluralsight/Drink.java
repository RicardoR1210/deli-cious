package com.pluralsight;

import java.math.BigDecimal;

public class Drink extends MenuItem{
    private int size;
    private String flavor;

    public Drink(String name, int size, String flavor) {
        super(name);
        this.size = size;
        this.flavor = flavor;
    }

    public int getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }
}
