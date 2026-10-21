package org.example.InternetStore;

import java.util.ArrayList;

public class StorageManager {
    private ArrayList<Item> items = new ArrayList<>();

    public void addItemToStorage(Item item) {
        items.add(item);
    }

    public void removeItemFromStorage(Item item) {
        items.remove(item);
    }

    public Item getItem(int storageIndex) {
        return items.get(storageIndex);
    }
}
