package org.example.FoodDelivery;

public class FoodDeliveryApp {
    public static void main(String... args) {
        Customer customer = new Customer();
        customer.setName("Ann Smiths");
        customer.setAddress("New York, 1st Avenue 1234");

        Order order = new Order();
        // Dodawanie wielu produktów do jednego zamówienia
        order.addItem(new OrderItem("Ragu", 1));
        order.addItem(new OrderItem("Garlic Bread", 2));
        order.addItem(new OrderItem("Coca-Cola", 3));

        OrderPreparer preparer = new OrderPreparer();
        preparer.prepareOrder(customer, order);

        BillCalculator calculator = new BillCalculator();
        calculator.calculateBill(order);

        DeliveryService deliveryService = new DeliveryService();
        deliveryService.delivery(customer, order);
    }
}