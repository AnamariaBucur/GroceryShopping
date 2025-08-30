# 🛒 Grocery Shopping Console App

This is a simple **Java console application** that simulates a grocery shopping experience.  
This project was built to practice **Java fundamentals** such as arrays, loops, classes, exceptions, methods, and object-oriented programming (OOP).

---

## 📖 Features
- ✅ Menu-Driven Interface: A clear and intuitive menu guides the user through all available actions
- ✅ View inventory of grocery items with **name, price, and stock**
- ✅ Search for items by name
- ✅ Add items to a **shopping cart**
- ✅ Calculate **total bill**
- ✅ Apply **discounts** based on total amount:
    - 10% off for totals > $20
    - 20% off for totals > $50
- ✅ Calculate **average price** of all items
- ✅ Filter items **below a given price**
- ✅ Manage **inventory stock** (stock decreases as items are purchased)
- ✅ Exception handling for invalid item names

---

## 🏗️ Project Structure
GroceryShopping

└── src

├── Main.java                     // Entry point of the program

├── model

│    ├── Item.java                 // Represents a grocery item

│    └── Inventory.java            // Manages stock & item operations

├── service

│    ├── Cart.java                 // Shopping cart logic

│    └── DiscountService.java      // Applies discounts

└── exception

└── ItemNotFoundException.java // Custom exception

---

## 🚀 How to Run
### Requirements
- Java 17 (or at least Java 11)
- IDE like **IntelliJ IDEA** or **Eclipse**
- Git installed (if you want to clone)

### Steps
1. Clone this repo:
   ```bash
   git clone https://github.com/AnamariaBucur/GroceryShopping.git

2. Open the project in your IDE (IntelliJ recommended)
3. Run **Main.java**
4. Use the menu in the console to start shopping! 🎉

## 🖥️ Sample Run
Menu:
1. Show Inventory
2. Add Item to Cart
3. Show Average Price
4. Filter Items Below Price
5. Checkout
6. Exit
   Choose an option: 1

--- Inventory ---

Apple - $0.5 (10 left)

Banana - $0.3 (15 left)

Bread - $2.0 (20 left)

Milk - $3.5 (8 left)

Eggs - $1.8 (12 left)

------------------
Choose an option: 2

Enter the name of the item to add: Apple

How many 'Apple' would you like to add? 2

Successfully added 2 of 'Apple' to your cart.


Choose an option: 5

--- Your Cart ---

Apple x2 - $1.00

------------------
Total Cost: $1.00

Checkout complete. Your cart is now empty.

Choose an option: 6

Thank you for shopping with us! Goodbye.
