package com.vendingmachine.state;

import com.vendingmachine.core.VendingMachine;
import com.vendingmachine.inventory.ItemType;

public class DispensingState implements State {

    private final VendingMachine machine;

    public DispensingState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney(int amount) {
        machine.notify("Please wait, dispensing");
    }

    @Override
    public void selectItem(ItemType type) {
        machine.notify("Please wait, dispensing");
    }

    @Override
    public void cancel() {
        machine.notify("Cannot cancel now");
    }
}
