package org.example.InternetStore;

public class ItemManager {
    public final int STATUS_NEW = 0;
    public final int STATUS_SOLD = 1;

    public Item produceItem(String name, int price) {
        return new Item(name, price);
    }

    public void sellItem(Item item) {
        item.setStatus(STATUS_SOLD);
    }
}
