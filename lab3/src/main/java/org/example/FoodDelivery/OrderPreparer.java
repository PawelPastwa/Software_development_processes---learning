package org.example.FoodDelivery;

public class OrderPreparer {
    public void prepareOrder(Customer customer, Order order) {
        System.out.println("Preparing order for customer -" + customer.getName() + " who has ordered:");
        for (OrderItem item : order.getItems()) {
            System.out.println("- " + item.getQuantity() + "x " + item.getItemName());
        }
    }
}