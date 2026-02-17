package com.vendingmachine.command;

import com.vendingmachine.core.VendingMachine;

public class InsertMoneyCommand implements Command {

    private final VendingMachine machine;
    private final int amount;

    public InsertMoneyCommand(VendingMachine machine, int amount) {
        this.machine = machine;
        this.amount = amount;
    }

    @Override
    public void execute() {
        machine.insertMoney(amount);
    }
}
