package com.store.main;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.store.order.Order;
import com.store.order.OrderStatus;

public class OrderManagement {

    private final List<Order> orders = new ArrayList<>();

    public void addOrder(Order order) {
        orders.add(order);
    }


    public void displaySummaryAndUpdate() {

        System.out.println("=== Initial Order Summary ===");

        Iterator<Order> iterator = orders.iterator();

        while (iterator.hasNext()) {
            Order order = iterator.next();

            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Amount: " + order.getAmount());
            System.out.println("Status: " + order.getStatus());
            System.out.println("--------------");

            if (order.getStatus() == OrderStatus.CANCELLED) {
                iterator.remove();
                System.out.println("→ Cancelled order removed");
            }
        }


        displayUpdatedSummary();
    }

 
    private void displayUpdatedSummary() {

        System.out.println("\n=== Updated Order Summary ===");

        if (orders.isEmpty()) {
            System.out.println("No active orders remaining.");
            return;
        }

        for (Order order : orders) {
            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Amount: " + order.getAmount());
            System.out.println("Status: " + order.getStatus());
            System.out.println("----------------");
        }
    }

    public List<Order> getOrders() {
        return List.copyOf(orders);
    }
}
