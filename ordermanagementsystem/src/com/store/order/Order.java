package com.store.order;
import java.util.Scanner;

public abstract class Order {
	private int orderId;
	private double amount;
	private OrderStatus status;
	
	private Scanner input = new Scanner(System.in);
	protected Order(int orderId, double amount, OrderStatus status){
		this.setOrderId(orderId);
		this.setAmount(amount);
		this.setStatus(status);
	}
	 public abstract void processOrder();
	 
	 public void getOrderSummary() {
		 System.out.println("-----Order Summary-----");
		 System.out.println("Order ID: " + getOrderId());
		 System.out.println("Amount: " + getAmount());
		 System.out.println("Status: " + getStatus());
	 }
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public double getAmount() {
		return amount;
	}
	public boolean setAmount(double newAmount) {
        if (newAmount >= 0) {
            this.amount = newAmount;
            return true;
        } else {
            System.out.println("Error: Amount cannot be negative. Value provided: " + newAmount);
            return false;
        }
 
    }
	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	public Scanner getInput() {
		return input;
	}
	public void setInput(Scanner input) {
		this.input = input;
	}
}
