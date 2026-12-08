package org.example;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Order o1 = new Order();

        Pizza p1 = new Pizza("Hawaiin",10,Pizza.Size.LARGE,new ArrayList<>(List.of("cheese","sauce","ham","pineapple")));
        o1.addItem(p1);
        o1.addItem(new Side("cheesy",9.99));

        System.out.println("Discounted price :" + p1.applyDiscount(30));

        for(MenuItem item : o1.getItems()){
            System.out.printf("Item %s of amount $%.2f%n %n", item.getName(), item.calculatePrice());
        }
        System.out.printf("Total is : $%.2f",o1.getTotal());
    }
}