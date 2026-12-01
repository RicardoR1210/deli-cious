package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich extends Menu{
    private String bread;
    private int size;
    private List<Topping> toppings;
    private boolean toasted;


    public Sandwich(String name, BigDecimal price,String Bread ,int size, boolean toasted) {
        super(name, price);
        this.bread = Bread;
        this.size = size;
        this.toppings = new ArrayList<>();
        this.toasted = toasted;
    }

    public String getBread() {
        return bread;
    }

    public int getSize() {
        return size;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public boolean isToasted() {
        return toasted;
    }
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }
}
