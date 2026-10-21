package org.example.FoodDelivery;

import java.util.Random;

public class BillCalculator {
    public void calculateBill(Order order) {
        Random rand = new Random();
        int totalAmt = 0;

        for (OrderItem item : order.getItems()) {
            totalAmt += rand.nextInt(100) * item.getQuantity();
        }

        order.setTotalBill(totalAmt);
        System.out.println("Order with order id "
                + order.getOrderId()
                + " has a total bill amount of "
                + order.getTotalBill());
    }
}