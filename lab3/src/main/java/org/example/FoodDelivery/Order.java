package org.example.FoodDelivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Order {
    private String orderId;
    private List<OrderItem> items = new ArrayList<>();
    private int totalBill;

    public Order() {
        Random random = new Random();
        this.orderId = "ORD-" + random.nextInt(1000);
    }

    public void addItem(OrderItem item) {
        this.items.add(item);
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public String getOrderId() {
        return orderId;
    }

    public int getTotalBill() {
        return totalBill;
    }

    public void setTotalBill(int totalBill) {
        this.totalBill = totalBill;
    }
}