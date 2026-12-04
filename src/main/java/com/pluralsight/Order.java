package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order implements PricedItem {
    private List<MenuItem> items;

    public Order() {
        this.items = new ArrayList<>();
    }
    public void addItem(MenuItem item) {
        this.items.add(item);
    }

    public void removeItem(int item) {
        if (item >= 0 && item < items.size()) {
            items.remove(item);
        } else {
            System.out.println("Invalid item selection.");
        }
    }
    public void clearOrder(){
        this.items.clear();
    }
    public List<MenuItem> getItems() {
        return items;
    }

    public BigDecimal getTotalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (MenuItem item : items) {
            totalPrice = totalPrice.add(item.getPrice());
        }
        return totalPrice;
    }
    @Override
    public BigDecimal getPrice() {
        return getTotalPrice();
    }
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
