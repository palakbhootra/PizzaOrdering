package org.example;

abstract class MenuItem {
    private String name;
    private double basePrice;

    MenuItem(String name, double basePrice){
        this.name = name;
        if(basePrice > 0) {
            this.basePrice = basePrice;
        }else{
            throw new IllegalArgumentException();
        }
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    abstract double calculatePrice();
}
