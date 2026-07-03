# E-Commerce System - Project Documentation

## 1. Introduction

The E-Commerce System is a console-based Java application developed using Object-Oriented Programming principles.

The application simulates basic online shopping operations. Users can view available products, add products to a shopping cart, update product quantities, view cart details, and complete checkout.

The system manages different product categories including Electronics, Clothing, and Books. Each product category follows its own discount policy.

The project focuses on implementing advanced Java OOP concepts in a structured and maintainable application.

---

## 2. Project Objectives

The main objectives of this project are:

- To understand Object-Oriented Programming concepts.
- To implement abstraction using an abstract product class.
- To create a product inheritance hierarchy.
- To demonstrate runtime polymorphism.
- To implement method overriding.
- To apply encapsulation for data protection.
- To use static members for Order ID generation.
- To implement shopping cart functionality.
- To develop an order management system.
- To organize Java classes using packages.
- To use the Java Collections Framework.

---

## 3. System Features

The E-Commerce System provides the following features:

- View available products.
- Manage different product categories.
- Calculate product-specific discounts.
- Add products to a shopping cart.
- Increase the quantity of existing cart products.
- Update product quantities.
- Remove products from the shopping cart.
- Calculate shopping cart totals.
- Generate customer orders.
- Generate unique Order IDs.
- Calculate 18% GST.
- Display complete order details.
- Manage generated orders.
- Provide a console-based interactive menu.

---

## 4. Object-Oriented Programming Concepts

### 4.1 Abstraction

The system uses an abstract Product class.

The Product class defines common attributes and behaviors shared by all product types.

Discount calculation is defined as a required behavior for products. Each specific product category provides its own discount calculation logic.

Abstraction allows the application to define a common product structure while allowing specialized implementations.

### 4.2 Inheritance

Inheritance is used to create the product hierarchy.

The Product class acts as the parent class.

The following classes inherit from Product:

- ElectronicsProduct
- ClothingProduct
- BookProduct

Common product information is maintained in the parent class, reducing code duplication.

### 4.3 Polymorphism

Runtime polymorphism is used to manage different product types through a common Product reference.

The system can store Electronics, Clothing, and Book products in the same product collection.

When product-specific behavior is executed, Java selects the appropriate implementation according to the actual product object.

### 4.4 Method Overriding

Each product category overrides the discount calculation behavior.

Electronics products use a 10% discount.

Clothing products use a 15% discount.

Book products use a 10% discount.

Method overriding allows child classes to provide specialized behavior.

### 4.5 Encapsulation

Encapsulation is implemented using private and protected attributes.

Class data is accessed and modified through class methods.

This approach protects internal object data and improves maintainability.

### 4.6 Static Members

The Order system uses a static order counter.

The order counter is shared between all Order objects.

It generates sequential unique Order IDs such as:

- ORD1000
- ORD1001
- ORD1002

### 4.7 Constructor Chaining

Child product classes initialize common product properties using the parent Product class constructor.

This centralizes initialization of product ID, product name, price, description, and stock quantity.

---

## 5. Product Hierarchy

The system follows the following inheritance hierarchy:

Product

- ElectronicsProduct
- ClothingProduct
- BookProduct

The Product class contains common product information.

### ElectronicsProduct

Represents electronic products.

Additional attributes:

- Brand
- Warranty duration

Discount: 10%

### ClothingProduct

Represents clothing products.

Additional attributes:

- Size
- Color
- Material

Discount: 15%

### BookProduct

Represents books.

Additional attributes:

- Author
- ISBN
- Number of pages

Discount: 10%

---

## 6. Package Structure

The application is organized into multiple Java packages.

### Products Package

The products package contains:

- Product
- ElectronicsProduct
- ClothingProduct
- BookProduct

This package manages the product hierarchy and product-specific discount behavior.

### Cart Package

The cart package contains:

- CartItem
- ShoppingCart

This package manages shopping cart operations.

### Orders Package

The orders package contains:

- Order
- OrderManager

This package manages order creation and generated orders.

### Main Application

The Main class connects all system components and provides the console-based menu.

---

## 7. Class Description

### Product

The Product class is the parent class of all product types.

Responsibilities:

- Store common product information.
- Define discount calculation behavior.
- Calculate the final product price.
- Display product information.

### ElectronicsProduct

Represents electronic products.

Responsibilities:

- Store brand information.
- Store warranty information.
- Calculate electronics discounts.
- Display electronics-specific information.

### ClothingProduct

Represents clothing products.

Responsibilities:

- Store clothing size.
- Store product color.
- Store material information.
- Calculate clothing discounts.
- Display clothing-specific information.

### BookProduct

Represents book products.

Responsibilities:

- Store author information.
- Store ISBN information.
- Store page count.
- Calculate book discounts.
- Display book-specific information.

### CartItem

Represents a single product entry in the shopping cart.

Responsibilities:

- Store a product.
- Store product quantity.
- Calculate the total amount for a cart item.

### ShoppingCart

Manages shopping cart operations.

Responsibilities:

- Add products.
- Update product quantities.
- Remove products.
- Calculate cart totals.
- Display shopping cart information.

### Order

Represents a customer order.

Responsibilities:

- Generate a unique Order ID.
- Store the order date.
- Store shopping cart information.
- Calculate GST.
- Calculate the final payable amount.
- Display order details.

### OrderManager

Manages generated orders.

Responsibilities:

- Store customer orders.
- Add new orders.
- Display generated orders.

### Main

The Main class is the entry point of the application.

Responsibilities:

- Initialize products.
- Display the application menu.
- Process user input.
- Manage shopping cart operations.
- Perform checkout.
- Create orders.

---

## 8. System Architecture

The application follows a modular architecture.

The Main Application communicates with three major system components:

- Product System
- Shopping Cart System
- Order Management System

The Product System manages product information and discounts.

The Shopping Cart System manages selected products and quantities.

The Order Management System handles checkout, GST calculation, and order generation.

This separation improves readability, maintainability, and code organization.

---

## 9. Shopping Cart Workflow

The shopping cart workflow is:

1. The user views available products.
2. The user enters a Product ID.
3. The system searches for the selected product.
4. The user enters the required quantity.
5. The product is added to the shopping cart.
6. If the product already exists, its quantity is increased.
7. The cart recalculates the total amount.
8. The user can view or update the cart.

---

## 10. Order Management Workflow

The order workflow is:

1. The user adds products to the shopping cart.
2. The user selects checkout.
3. The system verifies that the shopping cart is not empty.
4. A new Order object is created.
5. A unique Order ID is generated.
6. The current order date is recorded.
7. The cart subtotal is calculated.
8. GST is calculated.
9. The final payable amount is generated.
10. The order is stored by the OrderManager.
11. Order details are displayed.
12. The order status is displayed as Processing.

---

## 11. Discount System

The application uses product-specific discount policies.

| Product Type | Discount |
|--------------|----------|
| Electronics  | 10%      |
| Clothing     | 15%      |
| Books        | 10%      |

The final product price is calculated after applying the appropriate product discount.

---

## 12. GST Calculation

The application applies 18% GST during checkout.

The GST amount is calculated from the shopping cart subtotal.

Example:

Subtotal: ₹47,040.00

GST at 18%: ₹8,467.20

Final Amount: ₹55,507.20

---

## 13. Data Structures Used

The application uses the Java Collections Framework.

ArrayList is used to store products, shopping cart items, and generated orders.

The List interface allows the application to manage multiple objects dynamically.

The shopping cart uses a collection of CartItem objects.

The OrderManager uses a collection of Order objects.

---

## 14. Testing

The system was tested using multiple shopping scenarios.

| Test Case       | Input                    | Expected Result                |
|-----------------|--------------------------|--------------------------------|
| View Products   | Menu Choice 1            | Display all products           |
| Add Product     | E001 and Quantity 1      | Product added to cart          |
| Invalid Product | X001                     | Product not found              |
| View Cart       | Menu Choice 3            | Display shopping cart          |
| Update Quantity | E001 and Quantity 2      | Quantity updated               |
| Empty Checkout  | Checkout with empty cart | Display empty cart message     |
| Checkout        | Menu Choice 5            | Generate an order              |
| GST Calculation | Cart Total ₹1000         | Final amount ₹1180             |
| Exit            | Menu Choice 6            | Application closes             |

---

## 15. Limitations

The current version has the following limitations:

- Product data is stored directly in the application.
- No database is connected.
- Customer accounts are not implemented.
- User authentication is not available.
- Payment processing is not implemented.
- Product inventory validation is limited.
- Order data is not permanently stored.
- The application uses a console-based interface.

---

## 16. Future Scope

The project can be improved by adding:

- Customer account management.
- User registration and login.
- Wishlist functionality.
- Payment method abstraction.
- Online payment integration.
- Product searching.
- Product filtering.
- Product inventory management.
- MySQL database integration.
- Persistent order storage.
- Order status tracking.
- Delivery tracking.
- Spring Boot REST API.
- Web frontend.
- Mobile application support.

---

## 17. Conclusion

The E-Commerce System successfully demonstrates Advanced Object-Oriented Programming concepts using Java.

The project implements abstraction, inheritance, polymorphism, method overriding, encapsulation, static members, constructor chaining, Java Collections, and package organization.

The modular architecture separates product management, shopping cart functionality, and order management into independent packages.

This project provides a strong foundation for developing larger Java backend applications and can be extended using databases, REST APIs, and the Spring Boot framework.

---

## Author

Om Mishra

B.Tech Computer Science and Engineering

Specialization: Artificial Intelligence and Machine Learning