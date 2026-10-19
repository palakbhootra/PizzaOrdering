package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pizza extends MenuItem implements Discountable{

    enum Size{
        SMALL(0), MEDIUM(2), LARGE(4);

        final double extraPrice;

        private Size(double sizeExtra) {
            this.extraPrice = sizeExtra;
        }
    }

    private Size size;
    private List<String> toppings;


    public List<String> getToppings() {
        return toppings;
    }

    Pizza(String name, double basePrice, Size choosenSize, List<String> toppings){
        super(name,basePrice);
        this.size = choosenSize;

        if(toppings.isEmpty()){
            this.toppings = new ArrayList<>(List.of("cheese", "sauce"));
        }else{
            this.toppings = new ArrayList<>(toppings);
        }
    }

    @Override
    double calculatePrice() {
        double price = getBasePrice();
        price += size.extraPrice + (1.5* toppings.size());
        return price;
    }

    @Override
    public double applyDiscount(double percent) {
        if(percent > 90 || percent < 0){
            throw new IllegalArgumentException();
        }

        double price = calculatePrice();
        double discount = (price * percent)/100;
        return price - discount;
    }
}
