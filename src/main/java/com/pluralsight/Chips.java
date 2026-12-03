package com.pluralsight;

import java.math.BigDecimal;

public class Chips extends MenuItem {
    private String flavor;

    public Chips(String name, String flavor) {
        super(name);
        this.flavor = flavor;
    }

    public String getFlavor() {
        return flavor;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }
}
