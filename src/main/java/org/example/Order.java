package org.example;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<MenuItem> items = new ArrayList<>();

    public List<MenuItem> getItems() {
        return items;
    }

    //private double total = 0;

    public void addItem(MenuItem menuItem){
        items.add(menuItem);
        //total = getTotal(menuItem.calculatePrice());
    }

    public double getTotal(){
        double total = 0;
        for(MenuItem i : items){
            total += i.calculatePrice();
        }

        return total;
    }
}
