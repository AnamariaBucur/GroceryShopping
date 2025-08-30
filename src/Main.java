import exception.ItemNotFoundException;
import model.Inventory;
import model.Item;
import service.Cart;
import service.DiscountService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialize inventory
        Item[] items = {
                new Item("Apple", 0.50f, 10),
                new Item("Banana", 0.30f, 15),
                new Item("Bread", 2.00f, 20),
                new Item("Milk", 1.50f, 12),
                new Item("Eggs", 2.50f, 30),
                new Item("Cheese", 3.00f, 8),
                new Item("Chicken", 5.00f, 5),
                new Item("Rice", 1.00f, 25),
                new Item("Pasta", 1.20f, 18),
                new Item("Tomato", 0.80f, 22)
        };

        Inventory inventory = new Inventory(items);
        Cart cart = new Cart();
        DiscountService discountService = new DiscountService();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Show Inventory");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. Show Average Price");
            System.out.println("4. Filter Items Below Price");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); //consume newline

            try {
                switch (choice) {
                    case 1:
                        inventory.printInventory();
                        break;

                    case 2:
                        System.out.println("Enter item name: ");
                        String itemName = scanner.nextLine();
                        Item item = inventory.findItem(itemName);

                        System.out.println("Enter quantitiy: ");
                        int quantity = scanner.nextInt();
                        scanner.nextLine();

                        cart.addItem(item, quantity);
                        break;

                    case 3:
                        System.out.println("Average price: $" + inventory.calculateAveragePrice());
                        break;

                    case 4:
                        System.out.println("Enter max price: ");
                        float maxPrice = scanner.nextFloat();
                        scanner.nextLine();
                        inventory.showItemsBelowPrice(maxPrice);
                        break;

                    case 5:
                        float total = cart.getTotal();
                        float finalTotal = discountService.applyDiscount(total);
                        System.out.println("Final total: $" + finalTotal);
                        break;

                    case 6:
                        System.out.println("Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (ItemNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}