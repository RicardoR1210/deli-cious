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
        switch (size) {
            case 12:
                return new BigDecimal("2.00");
            case 16:
                return new BigDecimal("2.50");
            case 22:
                return new BigDecimal("3.00");
            default:
                throw new IllegalArgumentException("Invalid drink size");
        }
    }

    @Override
    public String toString() {
        return "  Size: " + size + " oz\n" +
                "  Flavor: " + flavor;
    }
}
