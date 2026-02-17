package com.vendingmachine.command;

import com.vendingmachine.core.VendingMachine;
import com.vendingmachine.inventory.ItemType;

public class SelectItemCommand implements Command {

    private final VendingMachine machine;
    private final ItemType type;

    public SelectItemCommand(VendingMachine machine, ItemType type) {
        this.machine = machine;
        this.type = type;
    }

    @Override
    public void execute() {
        machine.selectItem(type);
    }
}
