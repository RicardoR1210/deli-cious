package com.pluralsight;

import java.math.BigDecimal;

public abstract class Menu {
    private String name;

    public Menu(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public abstract BigDecimal getPrice(BigDecimal price);
}
