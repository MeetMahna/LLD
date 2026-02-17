package com.vendingmachine.state;

import com.vendingmachine.core.VendingMachine;
import com.vendingmachine.inventory.Item;
import com.vendingmachine.inventory.ItemType;

public class HasMoneyState implements State {

    private final VendingMachine machine;

    public HasMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertMoney(int amount) {
        machine.addBalance(amount);
    }

    @Override
    public void selectItem(ItemType type) {

        if (!machine.getInventory().isAvailable(type)) {
            machine.notify("Item out of stock");
            return;
        }

        Item item = machine.getInventory().dispenseItem(type);

        if (machine.getBalance() < item.getPrice()) {
            machine.notify("Insufficient balance");
            return;
        }

        machine.deductBalance(item.getPrice());
        machine.setState(machine.getDispensingState());
        machine.dispense(item);
    }

    @Override
    public void cancel() {
        machine.returnChange();
        machine.setState(machine.getIdleState());
    }
}
