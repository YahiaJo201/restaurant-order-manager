# Restaurant Order Manager

A console-based restaurant order management system written in Java. The project is built to practice choosing the right Java collection for each job: `ArrayList`, `LinkedList`, `HashMap`, and `LinkedHashMap` each have a clearly different responsibility.

## Features

- Manage the menu: add, remove, display, and search items (unique IDs enforced)
- Create orders and add or remove items; the order total is recalculated automatically every time items change
- Kitchen queue with first-in, first-out processing
- Search any order by ID, whatever its status
- Check an order's status, or view completed orders in completion order
- Cancel orders that have not been completed yet
- Safe input handling: invalid IDs, empty collections, and non-numeric input never crash the program

## Collection Design

| Collection | Used for | Why |
|---|---|---|
| `ArrayList<MenuItem>` | Menu | A simple list that is displayed and iterated over |
| `LinkedList<Order>` | Kitchen queue | The first order in is the first order processed (FIFO) |
| `HashMap<Integer, Order>` | All orders ever created | Fast lookup by order ID; a permanent record that never loses an order |
| `LinkedHashMap<Integer, Order>` | Completed orders | Lookup by ID while preserving the order in which orders were completed |

## Order Lifecycle

An order's state is controlled by the `OrderStatus` enum (no plain strings).

```
Create Order            -> PENDING
Add to Kitchen Queue    -> IN_KITCHEN
Process Next Order      -> COMPLETED
Cancel Order            -> CANCELLED
```

An order stays in the `HashMap` for its entire lifecycle, including after it is completed or cancelled.

Key rules enforced by the program:

- An order can only be queued once, and only while it is `PENDING`.
- An order with no items cannot be processed. It stays in the kitchen queue.
- Completed or cancelled orders cannot be modified.
- A completed or already-cancelled order cannot be cancelled.
- Cancelling an `IN_KITCHEN` order also removes it from the kitchen queue.

## Project Structure

```
restaurant-order-manager/
├── src/
│   ├── MenuItem.java      # A menu item: id, name, price, category
│   ├── OrderItem.java     # An item and quantity inside an order
│   ├── OrderStatus.java   # Enum: PENDING, IN_KITCHEN, COMPLETED, CANCELLED
│   ├── Order.java         # An order with automatic total calculation
│   ├── Restaurant.java    # Owns the collections and all operations
│   └── Main.java          # Console menu and user input
└── README.md
```

## How to Run

Requirements: JDK 17 or newer.

```bash
git clone https://github.com/<your-username>/restaurant-order-manager.git
cd restaurant-order-manager
javac -d out src/*.java
java -cp out Main
```

Or open the project in IntelliJ IDEA and run `Main`.

## Example Session

The program starts with four sample menu items (Burger, Pizza, Pasta, Cola). Creating order 101 for Ahmed, adding 2 Burgers and 1 Cola, then displaying it:

```
Order ID: 101
Customer Name: Ahmed
Status: PENDING
Burger x 2 = 300.0
Cola x 1 = 40.0
Total Price: 340.0
```

## What I Learned

- Choosing a collection by the job it does: indexed list, FIFO queue, fast key lookup, and ordered key lookup.
- Using `peek()` to inspect the head of a queue and `poll()` only once the checks pass, so an invalid order stays queued.
- Keeping derived data (the order total) consistent by recalculating it inside `addItem()` and `removeItem()`.
- Using an `enum` to control state instead of plain strings.
- Separating responsibilities: entities hold their own rules, `Restaurant` runs operations, and `Main` handles user input.
