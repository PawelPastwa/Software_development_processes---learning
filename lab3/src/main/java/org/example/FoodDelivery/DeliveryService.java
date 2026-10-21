package org.example.FoodDelivery;

public class DeliveryService {
    public void delivery(Customer customer, Order order) {
        System.out.println("Delivering the order for Customer " + customer.getName());
        System.out.println("Order with order id as " + order.getOrderId() + " being delivered.");
        System.out.println("Order is to be delivered to: " + customer.getAddress());
    }
}