package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Sandwich extends MenuItem {
    private String bread;
    private int size;
    private List<Topping> toppings;
    private boolean toasted;


    public Sandwich(String bread, int size, boolean toasted) {
        super("Sandwich");
        this.bread = bread;
        this.size = size;
        this.toppings = new ArrayList<>();
        this.toasted = toasted;
    }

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
        this.toppings.add(topping);
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = getBasePrice();
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (Topping topping : toppings) {
            totalPrice = totalPrice.add(getToppingPrice(topping));
        }

        return price.add(totalPrice);
    }


    private BigDecimal getBasePrice() {
        switch (size) {
            case 4:
                return new BigDecimal("5.50");
            case 8:
                return new BigDecimal("7.00");
            case 12:
                return new BigDecimal("8.50");
            default:
                throw new IllegalArgumentException("Invalid sandwich size");
        }
    }
    private BigDecimal getToppingPrice(Topping topping) {
        if (topping.getCategory().equals("Premium")) {
            if (topping.getType().equals("Meat")) {
                return getMeatPrice(topping.isExtra());
            } else if (topping.getType().equals("Cheese")) {
                return getCheesePrice(topping.isExtra());
            }
        }

        return BigDecimal.ZERO;
    }
    private BigDecimal getMeatPrice(boolean extra) {
        if (extra) {
            switch (size) {
                case 4:
                    return new BigDecimal("0.50");
                case 8:
                    return new BigDecimal("1.00");
                case 12:
                    return new BigDecimal("1.50");
            }
        } else {
            switch (size) {
                case 4:
                    return new BigDecimal("1.00");
                case 8:
                    return new BigDecimal("2.00");
                case 12:
                    return new BigDecimal("3.00");
            }
        }

        return BigDecimal.ZERO;
    }
    private BigDecimal getCheesePrice(boolean extra) {
        if (extra) {
            switch (size) {
                case 4:
                    return new BigDecimal("0.30");
                case 8:
                    return new BigDecimal("0.60");
                case 12:
                    return new BigDecimal("0.90");
            }
        } else {
            switch (size) {
                case 4:
                    return new BigDecimal("0.75");
                case 8:
                    return new BigDecimal("1.50");
                case 12:
                    return new BigDecimal("2.25");
            }
        }

        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {

            StringBuilder details = new StringBuilder();

            details.append("  Size: ").append(size).append(" inches\n");
            details.append("  Bread: ").append(bread).append("\n");

            if (toasted) {
                details.append("  Toasted: Yes\n");
            } else {
                details.append("  Toasted: No\n");
            }

            details.append("  Toppings:\n");

            for (Topping topping : toppings) {
                details.append("    ").append(topping.getName());

                if (topping.isExtra()) {
                    details.append(" (Extra)");
                }

                details.append("\n");
            }

            return details.toString();
        }
}
