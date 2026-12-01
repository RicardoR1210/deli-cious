package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich extends MenuItem {
    private String bread;
    private int size;
    private List<Topping> toppings;
    private boolean toasted;


    public Sandwich(String name ,String bread ,int size, boolean toasted) {
        super(name);
        this.bread = bread;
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

    @Override
    public BigDecimal getPrice() {
        switch (size){
            case 4:
                return new BigDecimal("5.50");
            case 8:
                return new BigDecimal("7.00");
            case 12:
                return new BigDecimal("8.50");

            default: System.out.println("Invalid sandwich size");
        }

    }
}
