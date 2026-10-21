package org.example.InternetStore;

public class Item {
    private String name;
    private int price;
    private int status;

    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}