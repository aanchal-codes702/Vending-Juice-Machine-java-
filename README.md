# Fresh Juice Vending Machine Simulator (Java)

A console-based interactive vending machine application built in Java to demonstrate core Object-Oriented Programming (OOPS) concepts.

## Features
- **Interactive Menu & Live Inventory:** Displays available juices, prices, and real-time stock counts.
- **Automated Checkout & Change Calculation:** Validates item codes, checks stock availability, verifies inserted cash, and calculates exact change.
- **Live Operator Restocking:** Supports a built-in `RESTOCK` command to replenish inventory dynamically without restarting the program.

## Project Structure
- `Product.java` – Encapsulates item attributes (`code`, `name`, `price`, `stock`) and stock-mutation methods.
- `VendingMachine.java` – Manages the `ArrayList<Product>` inventory, menu rendering, purchase validation, and restocking logic.
- `Main.java` – Handles the interactive `Scanner`-driven console loop.

## How to Run
```bash
javac *.java
java Main
