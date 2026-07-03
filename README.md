# 🛒 E-Commerce System - Java OOP Project

A console-based E-Commerce System developed using Java and Object-Oriented Programming concepts.

The project demonstrates inheritance, polymorphism, abstraction, method overriding, static members, collections, and Java package organization.

---

## 📌 Project Overview

The E-Commerce System allows users to:

- View available products
- Add products to a shopping cart
- Update product quantities
- View shopping cart details
- Calculate product-specific discounts
- Checkout products
- Generate orders
- Calculate GST
- Manage customer orders

The main objective of this project is to demonstrate Advanced Object-Oriented Programming concepts in Java.

---

## 🚀 Features

- Product hierarchy using inheritance
- Abstract Product class
- Electronics, Clothing, and Book product types
- Product-specific discount calculation
- Runtime polymorphism
- Shopping cart management
- Add products to cart
- Update cart quantity
- Automatic cart total calculation
- Order generation
- Automatic Order ID generation
- 18% GST calculation
- Order management system
- Console-based interactive menu
- Organized Java package structure

---

## 🧠 OOP Concepts Used

### 1. Abstraction

The `Product` class is an abstract class.

```java
public abstract class Product {
    public abstract double calculateDiscount();
}
```

The discount calculation logic is implemented by individual product classes.

---

### 2. Inheritance

The product classes inherit common properties and methods from the `Product` class.

```text
Product
   |
   |-- ElectronicsProduct
   |
   |-- ClothingProduct
   |
   |-- BookProduct
```

Example:

```java
public class ElectronicsProduct extends Product {
}
```

---

### 3. Polymorphism

Different product objects are stored using the `Product` reference type.

```java
List<Product> products = new ArrayList<>();
```

Example:

```java
Product product = new ElectronicsProduct(...);
```

When the following method is called:

```java
product.calculateDiscount();
```

Java executes the overridden method of the actual product object.

This demonstrates runtime polymorphism.

---

### 4. Method Overriding

Each product type provides its own discount calculation logic.

#### Electronics Product

```java
@Override
public double calculateDiscount() {
    return price * 0.10;
}
```

Electronics products receive a 10% discount.

#### Clothing Product

```java
@Override
public double calculateDiscount() {
    return price * 0.15;
}
```

Clothing products receive a 15% discount.

#### Book Product

```java
@Override
public double calculateDiscount() {
    return price * 0.10;
}
```

Book products receive a 10% discount.

---

### 5. Static Members

The `Order` class uses a static variable to automatically generate unique Order IDs.

```java
private static int orderCounter = 1000;
```

Example Order IDs:

```text
ORD1000
ORD1001
ORD1002
```

---

### 6. Encapsulation

Class attributes are protected or private and accessed using getter and setter methods.

Example:

```java
private int quantity;

public int getQuantity() {
    return quantity;
}

public void setQuantity(int quantity) {
    this.quantity = quantity;
}
```

---

## 📂 Project Structure

```text
ECommerceSystem
│
├── src
│   └── com
│       └── ecommerce
│           │
│           ├── products
│           │   ├── Product.java
│           │   ├── ElectronicsProduct.java
│           │   ├── ClothingProduct.java
│           │   └── BookProduct.java
│           │
│           ├── cart
│           │   ├── CartItem.java
│           │   └── ShoppingCart.java
│           │
│           ├── orders
│           │   ├── Order.java
│           │   └── OrderManager.java
│           │
│           └── Main.java
│
├── docs
│   └── UML-Diagram.png
│
├── data
│   └── product-catalog.txt
│
└── README.md
```

---

## 🏗️ System Architecture

The application follows a modular package-based architecture.

```text
Main
 |
 |---- Product System
 |        |
 |        |---- Product
 |        |---- ElectronicsProduct
 |        |---- ClothingProduct
 |        |---- BookProduct
 |
 |---- Shopping Cart System
 |        |
 |        |---- CartItem
 |        |---- ShoppingCart
 |
 |---- Order System
          |
          |---- Order
          |---- OrderManager
```

### Product Layer

Responsible for managing different product types and discount calculations.

### Cart Layer

Responsible for adding products, updating quantities, and calculating the total cart amount.

### Order Layer

Responsible for creating orders, generating Order IDs, and calculating GST.

### Main Application

Provides the console-based menu and connects all application components.

---

## 🔄 Application Workflow

```text
Start Application
       |
       v
Display Main Menu
       |
       v
View Products
       |
       v
Select Product
       |
       v
Add Product to Cart
       |
       v
View / Update Cart
       |
       v
Checkout
       |
       v
Generate Order
       |
       v
Calculate GST
       |
       v
Display Order Details
```

---

## 💰 Discount System

| Product Type | Discount |
|--------------|----------|
| Electronics | 10% |
| Clothing | 15% |
| Books | 10% |

The final product price is calculated using:

```text
Final Price = Product Price - Discount
```

---

## 🧾 GST Calculation

The application applies 18% GST during checkout.

```text
GST = Cart Total × 18%
```

Final order amount:

```text
Final Amount = Cart Total + GST
```

Example:

```text
Cart Total  = ₹47,040
GST (18%)   = ₹8,467.20
Final Total = ₹55,507.20
```

---

## 💻 Sample Output

```text
=== E-COMMERCE SYSTEM ===

1. View Products
2. Add to Cart
3. View Cart
4. Update Cart
5. Checkout
6. Exit

Enter your choice: 1
```

### Available Products

```text
ID: E001
Name: Smartphone X
Price: ₹50000.0
Description: Latest smartphone with 5G
Stock: 50
Discount: ₹5000.0
Final Price: ₹45000.0
Type: Electronics
Brand: TechBrand
Warranty: 24 months
```

### Shopping Cart

```text
=== SHOPPING CART ===

Product ID      Name                 Price      Qty       Total
----------------------------------------------------------------------
E001            Smartphone X         ₹45000.00  1         ₹45000.00
C001            Cotton T-Shirt       ₹1020.00   2         ₹2040.00
----------------------------------------------------------------------
Total Amount: ₹47040.00
```

### Order Details

```text
=== ORDER DETAILS ===

Order ID: ORD1000

Order Summary:

Subtotal: ₹47040.00
GST (18%): ₹8467.20
Final Amount: ₹55507.20

Thank you for your order!

ORDER CONFIRMED!
Status: Processing
```

---

## 🧪 Test Cases

| Test Case | Input | Expected Result |
|-----------|-------|-----------------|
| View Products | Choice 1 | Display all products |
| Add Product | E001, Quantity 1 | Product added to cart |
| Invalid Product | X001 | Product not found |
| View Cart | Choice 3 | Display cart products |
| Update Quantity | E001, Quantity 2 | Quantity updated |
| Empty Checkout | Choice 5 | Cart is empty message |
| Checkout | Choice 5 | Order generated |
| GST Calculation | Cart ₹1000 | Final ₹1180 |

---

## ⚙️ Technologies Used

- Java
- Object-Oriented Programming
- Java Collections Framework
- IntelliJ IDEA
- Git
- GitHub

---

## 🛠️ Setup Instructions

### Prerequisites

Install:

- Java JDK 17 or above
- IntelliJ IDEA
- Git

### Clone the Repository

```bash
git clone <your-repository-url>
```

### Open Project

1. Open IntelliJ IDEA.
2. Click `Open`.
3. Select the `ECommerceSystem` folder.
4. Configure Java JDK 17 or above.
5. Open `Main.java`.
6. Click the Run button.

---

## ▶️ Run the Application

Run:

```text
src/com/ecommerce/Main.java
```

The E-Commerce System menu will appear in the IntelliJ console.

---

## 🔮 Future Improvements

- Customer account management
- User login and registration
- Wishlist functionality
- Payment system
- Product search
- Product categories
- Database integration
- MySQL support
- Spring Boot REST API
- Web-based frontend
- Order delivery tracking

---

## 🎯 Learning Outcomes

Through this project, the following Java concepts were practiced:

- Abstract classes
- Abstract methods
- Inheritance
- Runtime polymorphism
- Method overriding
- Encapsulation
- Static variables
- Constructor chaining
- `super` keyword
- Java Collections
- ArrayList
- Package organization
- Object-oriented system design

---

## 👨‍💻 Author

**Om Mishra**

B.Tech Computer Science and Engineering  
Specialization: Artificial Intelligence & Machine Learning

---

## 📄 License

This project is developed for educational and learning purposes.