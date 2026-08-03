# Inventory Management System

A Java Swing desktop application for managing product inventory with SQLite database persistence.

## Features

- **Product Management** - Add, Search, Update, Delete products with full input validation
- **Stock Tracking** - Stock In / Stock Out with quantity checks
- **SQL Reporting** - Total Products, Inventory Value, Low Stock, Out of Stock, Highest Quantity
- **Persistent Storage** - All data stored in SQLite database (no server needed)
- **Professional UI** - Clean layout with proper spacing, fonts, and color coding

## Prerequisites

1. **Java JDK 8+** installed
2. **SQLite JDBC** JAR file in the `lib/` directory (already included)

> **No database server installation needed!** SQLite stores data in a local file (`inventory.db`) that is automatically created on first run.

## Project Structure

```
Inventory_Management_system/
|-- Main.java                  (Entry point)
|-- model/
|   +-- Product.java           (Product data model)
|-- database/
|   +-- DatabaseManager.java   (JDBC database operations)
|-- service/
|   +-- InventoryService.java  (Business logic layer)
|-- gui/
|   |-- InventoryGUI.java      (Main application window)
|   +-- ReportsDialog.java     (Reports window)
|-- lib/
|   +-- sqlite-jdbc-*.jar      (SQLite JDBC driver)
+-- README.md
```

## How to Compile

```bash
javac -encoding UTF-8 -cp "lib/*" model/Product.java database/DatabaseManager.java service/InventoryService.java gui/ReportsDialog.java gui/InventoryGUI.java Main.java
```

## How to Run

```bash
java -cp ".;lib/*" Main
```

> **Note**: On Linux/macOS, use `:` instead of `;` as the classpath separator:
> ```bash
> java -cp ".:lib/*" Main
> ```

## Validation Rules

| Field        | Rule                              |
|--------------|-----------------------------------|
| Product ID   | Must be a unique integer          |
| Product Name | Alphabets and spaces only         |
| Quantity     | Must be 0 or greater              |
| Price        | Must be greater than 0            |
