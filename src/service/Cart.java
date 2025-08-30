package service;

import model.Item;

public class Cart {
    private float total = 0;

    public void addItem (Item item, int quantity) {
        if (quantity > item.getStock()) {
            System.out.println("Sorry, only " + item.getStock() + " left of " + item.getName());
        } else {
            item.reduceStock(quantity);
            float cost = item.getPrice() * quantity;
            total += cost;
            System.out.println("Added " + quantity + " x " + item.getName() + ". Current total: $" + total);
        }
    }

    public float getTotal() {
        return total;
    }
}
