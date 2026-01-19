package com.store.payment;

import com.store.order.Order;
import com.store.order.OrderStatus;

public class OnlineOrder extends Order implements Payable {
	public OnlineOrder(int orderId, double amount, OrderStatus status) {
		super(orderId, amount, status);

	}


	public void processOrder() {
		 System.out.println("Order currently processing...");
		 System.out.println("Quick Rundown of the receipt: ");
		 System.out.println("Order ID: " + getOrderId());
		 System.out.println("Amount: " + getAmount());
		 System.out.println("Status: " + getStatus());
	}


	
	public void pay() {
		System.out.print("Please enter payment in cash: ");
	    int payment = getInput().nextInt();

	    if (payment >= getAmount()) {
	        System.out.println("Payment accepted!");
	        setStatus(OrderStatus.PAID);
	        System.out.println("Order status updated to: " + getStatus());
	    } else {
	        System.out.println("Insufficient payment. Order not paid.");
	    }
	}

}
