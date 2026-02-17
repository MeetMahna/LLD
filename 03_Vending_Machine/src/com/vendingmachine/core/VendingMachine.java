package com.vendingmachine.core;

import com.vendingmachine.inventory.*;
import com.vendingmachine.observer.DisplayListener;
import com.vendingmachine.state.*;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine {

    private static final VendingMachine INSTANCE = new VendingMachine();

    public static VendingMachine getInstance() {
        return INSTANCE;
    }

    private final Inventory inventory = new Inventory();
    private final List<DisplayListener> listeners = new ArrayList<>();

    private final State idleState;
    private final State hasMoneyState;
    private final State dispensingState;

    private State currentState;
    private int balance = 0;

    private VendingMachine() {
        idleState = new IdleState(this);
        hasMoneyState = new HasMoneyState(this);
        dispensingState = new DispensingState(this);
        currentState = idleState;
    }

    // Observer
    public void addListener(DisplayListener listener) {
        listeners.add(listener);
    }

    public void notify(String msg) {
        listeners.forEach(l -> l.showMessage(msg));
    }

    // State handling
    public void setState(State state) {
        currentState = state;
    }

    public State getIdleState() { return idleState; }
    public State getHasMoneyState() { return hasMoneyState; }
    public State getDispensingState() { return dispensingState; }

    // Inventory
    public Inventory getInventory() {
        return inventory;
    }

    // Balance
    public void addBalance(int amount) {
        balance += amount;
        notify("Balance: " + balance);
    }

    public void deductBalance(int amount) {
        balance -= amount;
    }

    public int getBalance() {
        return balance;
    }

    public void returnChange() {
        notify("Returning change: " + balance);
        balance = 0;
    }

    public void dispense(Item item) {
        notify("Dispensing: " + item.getType());
        returnChange();
        setState(idleState);
    }

    // Delegation
    public void insertMoney(int amount) {
        currentState.insertMoney(amount);
    }

    public void selectItem(ItemType type) {
        currentState.selectItem(type);
    }

    public void cancel() {
        currentState.cancel();
    }
}
