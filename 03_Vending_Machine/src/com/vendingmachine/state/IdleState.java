package com.vendingmachine.state;

import com.vendingmachine.core.VendingMachine;
import com.vendingmachine.inventory.ItemType;

public class IdleState implements State {

    private final VendingMachine machine;

    public IdleState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney(int amount) {
        machine.addBalance(amount);
        machine.setState(machine.getHasMoneyState());
    }

    @Override
    public void selectItem(ItemType type) {
        machine.notify("Insert money first");
    }

    @Override
    public void cancel() {
        machine.notify("No transaction to cancel");
    }
}
