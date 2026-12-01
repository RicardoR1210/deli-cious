package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich extends MenuItem {
    private String bread;
    private int size;
    private List<Topping> toppings;
    private boolean toasted;


    public Sandwich(String name, String bread, int size, boolean toasted) {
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
        BigDecimal price = BigDecimal.ZERO;
        switch (size) {
            case 4:
                price =new BigDecimal("5.50");
                break;
            case 8:
                price =new BigDecimal("7.00");
                break;
            case 12:
                price = new BigDecimal("8.50");
                break;

            default:
                System.out.println("Invalid sandwich size");
        }
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (Topping topping : toppings) {
            BigDecimal toppingPrice = BigDecimal.ZERO;
            if (topping.getCategory().equals("Premium")) {
                if (topping.getType().equals("Meat")) {
                    switch (size) {
                        case 4:
                            toppingPrice = new BigDecimal("1.00");
                            break;
                        case 8:
                            toppingPrice = new BigDecimal("2.00");
                            break;
                        case 12:
                            toppingPrice = new BigDecimal("3.00");
                            break;
                    }
                    totalPrice = totalPrice.add(toppingPrice);
                } else if (topping.getType().equals("Cheese")) {
                    switch (size) {
                        case 4:
                            toppingPrice = new BigDecimal(".75");
                            break;
                        case 8:
                            toppingPrice = new BigDecimal("1.50");
                            break;
                        case 12:
                            toppingPrice = new BigDecimal("2.25");
                            break;

                    }
                    totalPrice = totalPrice.add(toppingPrice);

                }
            }

        }
        return totalPrice.add(price);
    }
}
