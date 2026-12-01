package com.pluralsight;

import java.math.BigDecimal;

public abstract class Menu {
    private String name;
    private BigDecimal price;

    public Menu(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public BigDecimal getPrice() {
        return price;
    }
}
