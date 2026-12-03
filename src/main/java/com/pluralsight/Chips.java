package com.pluralsight;

import java.math.BigDecimal;

public class Chips extends MenuItem {
    private String type;

    public Chips(String name, String type) {
        super(name);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String toString() {
        return " Type: " + type;
    }
}
