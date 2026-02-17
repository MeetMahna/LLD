package vendingmachine.machine;

import vendingmachine.model.*;
import vendingmachine.observer.DisplayListener;
import vendingmachine.state.*;

import java.util.*;

public class VendingMachine {

    private static final VendingMachine INSTANCE = new VendingMachine();

    public static VendingMachine getInstance() {
        return INSTANCE;
    }

    private final Map<Integer, Slot> slots = new HashMap<>();
    private final List<DisplayListener> observers = new ArrayList<>();

    private int balance = 0;

    private final State idleState;
    private final State hasMoneyState;
    private final State dispensingState;

    private State currentState;

    private VendingMachine() {
        idleState = new IdleState(this);
        hasMoneyState = new HasMoneyState(this);
        dispensingState = new DispensingState(this);
        currentState = idleState;
    }

    // Observer
    public void addObserver(DisplayListener observer) {
        observers.add(observer);
    }

    public void notifyObservers(String msg) {
        observers.forEach(o -> o.onMessage(msg));
    }

    // Slots
    public void addSlot(Slot slot) {
        slots.put(slot.getSlotNumber(), slot);
    }

    public Slot getSlot(int slotNumber) {
        return slots.get(slotNumber);
    }

    public Collection<Slot> getAllSlots() {
        return slots.values();
    }

    // State access
    public void setState(State state) {
        currentState = state;
    }

    public State getIdleState() {
        return idleState;
    }

    public State getHasMoneyState() {
        return hasMoneyState;
    }

    public State getDispensingState() {
        return dispensingState;
    }

    // Balance
    public int getBalance() {
        return balance;
    }

    public void addBalance(int amount) {
        balance += amount;
        notifyObservers("Balance: ₹" + balance);
    }

    public void deductBalance(int amount) {
        balance -= amount;
    }

    public void returnChange() {
        notifyObservers("Returning change: ₹" + balance);
        balance = 0;
    }

    // Actions
    public void dispense(Slot slot) {
        Item item = slot.dispense();
        notifyObservers("Dispensed: " + item);
        returnChange();
        setState(idleState);
    }

    public void insertMoney(int amount) {
        currentState.insertMoney(amount);
    }

    public void selectSlot(int slotNumber) {
        currentState.selectSlot(slotNumber);
    }

    public void cancel() {
        currentState.cancel();
    }
}
