# Simple Inventory Tracker

A beginner-friendly, menu-driven Java console application for managing a small product inventory. This project demonstrates Core Java, object-oriented programming, the `ArrayList` collection, linear searching, and comparator-based sorting.

## Features

- Add products with an ID, name, price, and quantity
- Display all products
- Search by product ID or product name
- Sort products by name, price, or quantity
- Remove a product using its ID
- Validate basic user input and prevent duplicate product IDs

## Technologies and concepts

- Java 15 or a compatible JDK
- Classes and objects
- Encapsulation
- `ArrayList<Product>`
- Linear search
- `Comparator` and `Collections.sort()`
- Loops, conditionals, and methods
- Exception handling for invalid numeric input

## Project structure

```text
Simple-Inventory-Tracker/
├── src/
│   ├── Product.java
│   ├── InventoryManager.java
│   └── Main.java
├── README.md
└── .gitignore
```

## Requirements

Install a JDK (Java 15 or later) and verify that Java is available in your terminal:

```bash
java -version
javac -version
```

## How to compile and run

Open a terminal in the project folder.

### macOS / Linux

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

### Windows (Command Prompt or PowerShell)

```powershell
mkdir out
javac -d out src\*.java
java -cp out Main
```

The program runs in the terminal. Follow the numbered menu to use the application.

## Example data to enter

You can enter these sample products to test the program:

| ID | Name | Price | Quantity |
|---:|---|---:|---:|
| 101 | Notebook | 60.00 | 25 |
| 102 | Pen | 10.00 | 100 |
| 103 | Backpack | 850.00 | 8 |

For example, searching for product ID `102` should display the Pen record.

## Notes and limitations

- Product records are stored in memory using an `ArrayList`.
- Records are cleared when the program exits. File or database storage is not included in this version.
- Product IDs must be unique.
- Searching by name is case-insensitive and matches the complete product name.
- Sorting is in ascending order.

## Future improvements

- Save and load inventory records using file handling
- Update existing product details
- Add low-stock alerts
- Introduce a graphical user interface or database

## Author

Bipasha Roy  
B.Tech – Computer Science and Engineering (AI/ML)

## Academic project

Simple Inventory Tracker — Object-Oriented Programming with Java.
