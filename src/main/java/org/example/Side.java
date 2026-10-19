package org.example;

public class Side extends MenuItem{

    Side(String name, double basePrice){
        super(name, basePrice);
    }

    @Override
    double calculatePrice() {
        return getBasePrice();
    }
}
