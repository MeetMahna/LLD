package com.vendingmachine.state;

import com.vendingmachine.inventory.ItemType;

public interface State {
    void insertMoney(int amount);
    void selectItem(ItemType type);
    void cancel();
}
