# Inventory Management System

## Overview

Inventory Management System is a Java Swing desktop application developed to manage inventory efficiently through a simple graphical user interface.

The application allows users to perform product management operations, track inventory stock, and store product information permanently using SQL.

---

## Features

### Product Management
- Add Product
- Search Product
- Update Product
- Delete Product

### Stock Tracking
- Increase Stock
- Decrease Stock
- Prevent Negative Stock
- Real-time Quantity Updates

### SQL Integration
- Permanent Database Storage
- Load Products Automatically
- CRUD Operations using JDBC
- SQL Reporting

### Validation
- Unique Product ID
- Product Name Validation
- Quantity Validation
- Price Validation
- User-friendly Error Messages

### User Interface
- Simple Java Swing GUI
- Product Table
- Easy Navigation
- Clean Layout

---

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- Object-Oriented Programming (OOP)

---

## Project Structure

```
Inventory_Management_System/
│
├── Main.java
├── Product.java
├── InventoryService.java
├── InventoryGUI.java
├── DatabaseConnection.java
├── run.bat
└── README.md
```

---

## Requirements

- Java JDK 17 or later
- MySQL Server
- MySQL JDBC Driver

---

## Database

Create the required database and products table before running the application.

Example:

```sql
CREATE DATABASE inventory_db;

USE inventory_db;

CREATE TABLE products(
    id INT PRIMARY KEY,
    name VARCHAR(100),
    quantity INT,
    price DOUBLE
);
```

---

## How to Run

### Method 1 (Recommended)

Run the application using the provided batch file:

```text
cmd /c run.bat
```

---

### Method 2

Compile manually:

```bash
javac *.java
```

Run:

```bash
java Main
```

---

## Functionalities

- Add new products
- Search products by Product ID
- Update product details
- Delete products
- Manage stock quantity
- Display inventory in table format
- Store data permanently using SQL
- Generate inventory reports

---

## Future Improvements

- Product Categories
- Export Reports
- Dashboard Analytics
- Barcode Support

---

## Author

Shruti Somvanshi
