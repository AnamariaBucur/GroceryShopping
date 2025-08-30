package model;

import exception.ItemNotFoundException;

public class Inventory {
    private Item[] items;
    public Inventory(Item[] items) {
        this.items = items;
    }
    public Item findItem(String name) throws ItemNotFoundException {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        throw new ItemNotFoundException("Item '" + name + "' not found.");
    }
    public void showItemsBelowPrice(float maxPrice) {
        System.out.println("Items cheaper that $" + maxPrice + ":");
        for (Item item : items) {
            if (item.getPrice() < maxPrice) {
                System.out.println(item);
            }
        }
    }
    public float calculateAveragePrice() {
        float sum = 0;
        for (Item item : items) {
            sum += item.getPrice();
        }
        return sum / items.length;
    }
    public void printInventory() {
        for (Item item : items) {
            System.out.println(item);
        }
    }
}
