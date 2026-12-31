# Inventory Management System

A simple console-based Inventory Management System written in Java using the Java Collection Framework.

## Features
- Add a product
- View all products
- Search by product ID
- Update product details
- Delete a product

## Java concepts used
- `HashMap<Integer, Product>` stores products using product ID as the key.
- `ArrayList<Product>` is used to create a list for displaying products.
- Classes, objects, methods, loops, and conditional statements.

## Requirements
- Java JDK 8 or later

## How to run
Open a terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out Main
```

The program stores data in memory while it is running. Products are not saved after the program is closed.
