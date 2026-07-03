package com.ecommerce;

import com.ecommerce.cart.ShoppingCart;
import com.ecommerce.orders.Order;
import com.ecommerce.orders.OrderManager;
import com.ecommerce.products.BookProduct;
import com.ecommerce.products.ClothingProduct;
import com.ecommerce.products.ElectronicsProduct;
import com.ecommerce.products.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Product> products = new ArrayList<>();

        products.add(
                new ElectronicsProduct(
                        "E001",
                        "Smartphone X",
                        50000,
                        "Latest smartphone with 5G",
                        50,
                        "TechBrand",
                        24
                )
        );

        products.add(
                new ClothingProduct(
                        "C001",
                        "Cotton T-Shirt",
                        1200,
                        "100% Cotton T-Shirt",
                        100,
                        "M",
                        "Blue",
                        "Cotton"
                )
        );

        products.add(
                new BookProduct(
                        "B001",
                        "Java Programming",
                        800,
                        "Learn Java from scratch",
                        75,
                        "John Doe",
                        "978-3-16-148410-0",
                        400
                )
        );

        ShoppingCart cart = new ShoppingCart();

        OrderManager orderManager = new OrderManager();

        int choice;

        do {

            System.out.println("\n=== E-COMMERCE SYSTEM ===");

            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Update Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n=== AVAILABLE PRODUCTS ===");

                    for (Product product : products) {
                        product.displayInfo();
                    }

                    break;

                case 2:

                    System.out.print("Enter Product ID: ");

                    String productId = scanner.next();

                    System.out.print("Enter Quantity: ");

                    int quantity = scanner.nextInt();

                    Product selectedProduct = null;

                    for (Product product : products) {

                        if (product.getId()
                                .equalsIgnoreCase(productId)) {

                            selectedProduct = product;

                            break;
                        }
                    }

                    if (selectedProduct != null) {

                        cart.addItem(
                                selectedProduct,
                                quantity
                        );

                        System.out.println(
                                selectedProduct.getName()
                                        + " added to cart!"
                        );

                    } else {

                        System.out.println(
                                "Product not found!"
                        );
                    }

                    break;

                case 3:

                    cart.displayCart();

                    break;

                case 4:

                    System.out.print(
                            "Enter Product ID: "
                    );

                    String updateId = scanner.next();

                    System.out.print(
                            "Enter New Quantity: "
                    );

                    int newQuantity = scanner.nextInt();

                    cart.updateQuantity(
                            updateId,
                            newQuantity
                    );

                    System.out.println(
                            "Cart updated!"
                    );

                    break;

                case 5:

                    if (cart.getItems().isEmpty()) {

                        System.out.println(
                                "Cart is empty!"
                        );

                    } else {

                        Order order = new Order(cart);

                        orderManager.addOrder(order);

                        order.displayOrder();

                        System.out.println(
                                "\nORDER CONFIRMED!"
                        );

                        System.out.println(
                                "Order ID: "
                                        + order.getOrderId()
                        );

                        System.out.println(
                                "Status: Processing"
                        );
                    }

                    break;

                case 6:

                    System.out.println(
                            "Thank you for using E-Commerce System!"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice!"
                    );
            }

        } while (choice != 6);

        scanner.close();
    }
}