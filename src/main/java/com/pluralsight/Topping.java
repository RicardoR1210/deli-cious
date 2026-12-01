package com.pluralsight;


public class Topping {
    private String name;
    private String category;
    private String type;

    public Topping(String name, String category, String type) {
        this.name = name;
        this.category = category;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }
    public String getType() {
        return type;
    }
}
