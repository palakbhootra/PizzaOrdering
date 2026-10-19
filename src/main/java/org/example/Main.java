package org.example;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Order o1 = new Order();

        o1.addItem(new Pizza("Hawaiin",10,Pizza.Size.LARGE,new ArrayList<>(List.of("cheese","sauce","ham","pineapple"))));
        o1.addItem(new Side("cheesy",9.99));

        for(MenuItem item : o1.getItems()){
            System.out.println(item.getName() + "   " + item.calculatePrice());
        }
        System.out.println("Total is :" + o1.getTotal());
    }
}