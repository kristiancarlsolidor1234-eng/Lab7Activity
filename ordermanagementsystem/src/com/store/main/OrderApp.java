package com.store.main;

import com.store.payment.OnlineOrder;
import com.store.order.OrderStatus;

public class OrderApp {

    public static void main(String[] args) {

        OrderManagement manager = new OrderManagement();

        manager.addOrder(new OnlineOrder(101, 69.69, OrderStatus.PENDING));
        manager.addOrder(new OnlineOrder(102, 420.67, OrderStatus.PAID));
        manager.addOrder(new OnlineOrder(103, 5000000.42, OrderStatus.CANCELLED));

        manager.displaySummaryAndUpdate();
    }
}
