package com.vendingmachine.command;

import com.vendingmachine.core.VendingMachine;

public class CancelCommand implements Command {

    private final VendingMachine machine;

    public CancelCommand(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void execute() {
        machine.cancel();
    }
}
