package com.vendingmachine.inventory;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private final Map<ItemType, Item> items = new HashMap<>();
    private final Map<ItemType, Integer> stock = new HashMap<>();

    public void addItem(Item item, int quantity) {
        items.put(item.getType(), item);
        stock.put(item.getType(), quantity);
    }

    public boolean isAvailable(ItemType type) {
        return stock.getOrDefault(type, 0) > 0;
    }

    public Item dispenseItem(ItemType type) {
        if (!isAvailable(type)) return null;
        stock.put(type, stock.get(type) - 1);
        return items.get(type);
    }
}
