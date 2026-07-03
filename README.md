# 🛒 E-Commerce System - Java OOP Project

A console-based E-Commerce System developed using Java and Object-Oriented Programming principles.

This project demonstrates advanced OOP concepts such as inheritance, polymorphism, abstraction, encapsulation, method overriding, static members, and package organization.

---

## 📌 Project Overview

The E-Commerce System is a Java console application designed to simulate basic online shopping operations.

The system allows users to view available products, add products to a shopping cart, update product quantities, view cart details, and checkout to generate an order.

Different product categories use different discount rules. The application also calculates GST during checkout and generates unique Order IDs.

The main objective of this project is to understand and implement Advanced Object-Oriented Programming concepts in Java.

---

## 🚀 Features

- View available products
- Electronics product management
- Clothing product management
- Book product management
- Product-specific discounts
- Add products to shopping cart
- Update cart quantities
- View shopping cart
- Automatic cart total calculation
- Checkout functionality
- Automatic Order ID generation
- 18% GST calculation
- Order generation
- Order management
- Console-based interactive menu
- Organized package structure

---

## 🧠 OOP Concepts Used

### 1. Abstraction

The project uses an abstract Product class.

The Product class defines the common properties and behaviors shared by all products.

The discount calculation behavior is defined at the parent level but implemented separately by each product category.

This ensures that every product type provides its own discount calculation logic.

---

### 2. Inheritance

ElectronicsProduct, ClothingProduct, and BookProduct inherit common properties and functionality from the Product class.

The inheritance hierarchy is:

Product  
├── ElectronicsProduct  
├── ClothingProduct  
└── BookProduct

Inheritance reduces code duplication and allows common product functionality to be maintained in a single parent class.

---

### 3. Polymorphism

The application uses runtime polymorphism to manage different product types.

Electronics, Clothing, and Book objects can be handled using a common Product reference.

When discount calculation or product information functionality is executed, Java selects the appropriate behavior based on the actual product object.

This allows the application to process multiple product types using common logic.

---

### 4. Method Overriding

Each product category provides its own implementation of discount calculation.

Electronics products receive a 10% discount.

Clothing products receive a 15% discount.

Book products receive a 10% discount.

This demonstrates method overriding because child classes provide specialized behavior for functionality defined by the parent class.

---

### 5. Encapsulation

The project uses private and protected class attributes.

Data is accessed and modified through class methods.

Encapsulation protects object data and prevents unnecessary direct access to internal class properties.

---

### 6. Static Members

The Order system uses a static order counter.

The counter is shared between all Order objects and is used to generate unique Order IDs.

Example Order IDs:

- ORD1000
- ORD1001
- ORD1002

Each new order receives a new Order ID.

---

### 7. Constructor Chaining

Child product classes initialize common product information through the parent Product class.

This allows common attributes such as product ID, name, price, description, and stock quantity to be initialized in a centralized manner.

---

## 📂 Project Structure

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
├── README.md  
├── .gitignore  
└── ECommerceSystem.iml

---

## 🏗️ System Architecture

The application follows a modular package-based architecture.

The project is divided into four major components:

1. Product System
2. Shopping Cart System
3. Order Management System
4. Main Application

Each component has a specific responsibility.

---

## 📦 Product System

The Product System manages all available product types.

The Product class acts as the parent class for all products.

### Product

Stores common product information:

- Product ID
- Product name
- Product price
- Product description
- Stock quantity

### ElectronicsProduct

Represents electronic products.

Additional information includes:

- Brand
- Warranty duration

Electronics products receive a 10% discount.

### ClothingProduct

Represents clothing products.

Additional information includes:

- Size
- Color
- Material

Clothing products receive a 15% discount.

### BookProduct

Represents book products.

Additional information includes:

- Author
- ISBN
- Number of pages

Book products receive a 10% discount.

---

## 🛒 Shopping Cart System

The Shopping Cart System manages products selected by the user.

The cart stores multiple CartItem objects.

Each cart item contains:

- Product
- Quantity
- Item total

The ShoppingCart provides the following functionality:

- Add products
- Increase product quantity
- Remove products
- Update product quantity
- Calculate item totals
- Calculate total cart amount
- Display shopping cart details

If a product already exists in the cart, the quantity of the existing product is increased.

---

## 📋 Order Management System

The Order Management System handles customer orders.

When a user completes checkout, a new order is created.

Each order contains:

- Unique Order ID
- Order date
- Shopping cart information
- Subtotal
- GST amount
- Final order amount

The OrderManager stores and manages generated orders.

---

## 💰 Discount System

| Product Type | Discount |
|--------------|----------|
| Electronics  | 10%      |
| Clothing     | 15%      |
| Books        | 10%      |

The discount is automatically calculated based on the product category.

The final product price is the original product price minus the product discount.

---

## 💵 GST Calculation

The application applies 18% GST during checkout.

The GST amount is calculated from the shopping cart total.

The final order amount contains:

- Shopping cart subtotal
- 18% GST
- Final payable amount

### Example

Cart Total: ₹47,040.00

GST at 18%: ₹8,467.20

Final Amount: ₹55,507.20

---

## 🔄 Application Workflow

1. Start the application.
2. Display the E-Commerce System menu.
3. View available products.
4. Select a product.
5. Enter the required quantity.
6. Add the product to the shopping cart.
7. View the shopping cart.
8. Update product quantities if required.
9. Select checkout.
10. Generate a new order.
11. Calculate 18% GST.
12. Display order details.
13. Confirm the order.
14. Exit the application.

---

## 💻 Application Menu

The application provides the following menu options:

1. View Products
2. Add to Cart
3. View Cart
4. Update Cart
5. Checkout
6. Exit

The user enters a menu choice to perform the required operation.

---

## 📊 Sample Product Details

### Electronics Product

Product ID: E001  
Name: Smartphone X  
Price: ₹50,000  
Description: Latest smartphone with 5G  
Stock Quantity: 50  
Brand: TechBrand  
Warranty: 24 Months  
Discount: 10%

### Clothing Product

Product ID: C001  
Name: Cotton T-Shirt  
Price: ₹1,200  
Description: 100% Cotton T-Shirt  
Stock Quantity: 100  
Size: M  
Color: Blue  
Material: Cotton  
Discount: 15%

### Book Product

Product ID: B001  
Name: Java Programming  
Price: ₹800  
Description: Learn Java from Scratch  
Stock Quantity: 75  
Author: John Doe  
ISBN: 978-3-16-148410-0  
Pages: 400  
Discount: 10%

---

## 📊 Sample Order Summary

Order ID: ORD1000

Status: Processing

Subtotal: ₹47,040.00

GST at 18%: ₹8,467.20

Final Amount: ₹55,507.20

Order Status: Confirmed

---

## 🧪 Testing

The application was tested using different user inputs and shopping scenarios.

| Test Case       | Input                    | Expected Result                |
|-----------------|--------------------------|--------------------------------|
| View Products   | Menu Choice 1            | Display all available products |
| Add Electronics | E001 and Quantity 1      | Product added to cart          |
| Add Clothing    | C001 and Quantity 2      | Product added to cart          |
| Invalid Product | X001                     | Product not found              |
| View Cart       | Menu Choice 3            | Display shopping cart          |
| Update Quantity | E001 and Quantity 2      | Quantity updated               |
| Empty Checkout  | Checkout with empty cart | Display empty cart message     |
| Checkout        | Menu Choice 5            | Generate new order             |
| GST Calculation | Cart total ₹1000         | Final amount ₹1180             |
| Exit            | Menu Choice 6            | Application closes             |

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

The following software is required:

- Java JDK 17 or above
- IntelliJ IDEA
- Git

### Project Setup

1. Download or clone the project repository.
2. Open IntelliJ IDEA.
3. Select the Open option.
4. Select the ECommerceSystem project folder.
5. Configure Java JDK 17 or above.
6. Open the Main.java file.
7. Run the Main class.
8. Use the IntelliJ console to interact with the application.

---

## ▶️ How to Run

Open the project in IntelliJ IDEA.

Navigate to:

src → com → ecommerce → Main.java

Run the Main class.

The E-Commerce System menu will appear in the console.

Enter a menu choice and follow the instructions displayed by the application.

---

## 🎯 Learning Outcomes

This project helped in understanding:

- Abstract classes
- Abstract methods
- Inheritance
- Runtime polymorphism
- Method overriding
- Encapsulation
- Static variables
- Static members
- Constructor chaining
- Parent and child classes
- Java Collections
- ArrayList
- Package organization
- Object-Oriented System Design

---

## 🔮 Future Improvements

The following features can be added in future versions:

- Customer accounts
- User registration
- User login
- Wishlist
- Payment methods
- Payment interface
- Product search
- Product categories
- Stock validation
- Product inventory management
- Order status tracking
- Delivery tracking
- Product catalog file support
- MySQL database integration
- Spring Boot REST API
- Web-based frontend

---

## 👨‍💻 Author

**Om Mishra**

B.Tech Computer Science and Engineering  
Specialization: Artificial Intelligence & Machine Learning

---

## 📄 License

This project is developed for educational and learning purposes.