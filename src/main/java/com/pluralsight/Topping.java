package com.pluralsight;


public class Topping {
    private String name;
    private String category;
    private String type;
    private boolean extra;

    public Topping(String name, String category, String type, boolean extra) {
        this.name = name;
        this.category = category;
        this.type = type;
        this.extra = extra;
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
    public boolean isExtra() {
        return extra;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }
}
