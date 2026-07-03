package com.ecommerce.orders;

import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    private List<Order> orders;

    public OrderManager() {
        orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);

        System.out.println(
                "Order " + order.getOrderId() + " confirmed!"
        );
    }

    public void displayAllOrders() {

        if (orders.isEmpty()) {

            System.out.println("No orders available.");

            return;
        }

        for (Order order : orders) {
            order.displayOrder();
        }
    }
}