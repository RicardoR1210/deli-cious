package com.pluralsight;

import java.math.BigDecimal;

public class Sandwich extends Menu{
    private String bread;
    private int size;


    public Sandwich(String name, BigDecimal price) {
        super(name, price);
    }

}
