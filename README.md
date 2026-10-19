# Pizza Ordering System

A small pizza ordering app in Java, built with Maven. I made it as part of my Java refresh to practice object-oriented programming.

## Day 1: What I built

- **MenuItem**: an abstract parent class. It holds a name and a base price, and refuses a negative price by throwing an `IllegalArgumentException`.
- **Pizza**: extends `MenuItem`. It has a size (SMALL, MEDIUM or LARGE) and a list of toppings. Price = base price + size extra + $1.50 per topping. An empty topping list gets cheese and sauce by default.
- **Side**: extends `MenuItem`. Wings, garlic bread, and so on. Price = base price.
- **Discountable**: an interface with `applyDiscount(percent)`. Only `Pizza` implements it, so a "30% off pizza" deal does not apply to sides.
- **Order**: keeps a private list of `MenuItem` and calculates the total.
- **Main**: creates an order, loops through the items, and prints each price and the total.

## 3 things I learned

1. OOPS concept
2. **Polymorphism:** `Order` calls `calculatePrice()` on every item without caring if it is a pizza or a side. Each item knows how to price itself.
3. **Enums can hold data:** each pizza size carries its own extra price, so adding a new size means changing only one place.
4. **Encapsulation protects data:** the pizza keeps its own copy of the toppings list, and `getTotal()` calculates fresh each time, so the numbers cannot get out of date.

## How to run

Open the project in IntelliJ IDEA (JDK 21), then run the `main` method in `Main.java`.