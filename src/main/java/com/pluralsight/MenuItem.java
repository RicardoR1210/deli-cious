package com.pluralsight;


public abstract class MenuItem implements PricedItem {
    private String name;

    public MenuItem(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
