package com.vendingmachine;

import com.vendingmachine.command.*;
import com.vendingmachine.core.VendingMachine;
import com.vendingmachine.inventory.*;
import com.vendingmachine.observer.Display;

public class Main {

    public static void main(String[] args) {

        VendingMachine vm = VendingMachine.getInstance();
        vm.addListener(new Display());

        // Load inventory
        vm.getInventory().addItem(new Item(ItemType.CHOCOLATE, 25), 2);
        vm.getInventory().addItem(new Item(ItemType.COLD_DRINK, 30), 1);

        // Simulate actions
        new InsertMoneyCommand(vm, 20).execute();
        new SelectItemCommand(vm, ItemType.CHOCOLATE).execute();

        new InsertMoneyCommand(vm, 10).execute();
        new SelectItemCommand(vm, ItemType.CHOCOLATE).execute();
    }
}
