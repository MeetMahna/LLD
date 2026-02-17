package vendingmachine.state;

import vendingmachine.machine.VendingMachine;
import vendingmachine.model.Item;
import vendingmachine.model.Slot;

public class HasMoneyState implements State {

    private final VendingMachine vm;

    public HasMoneyState(VendingMachine vm) {
        this.vm = vm;
    }

    @Override
    public void insertMoney(int amount) {
        vm.addBalance(amount);
    }

    @Override
    public void selectSlot(int slotNumber) {
        Slot slot = vm.getSlot(slotNumber);
        if (slot == null || !slot.hasItem()) {
            vm.notifyObservers("Invalid or empty slot");
            return;
        }

        Item item = slot.getItem();
        if (vm.getBalance() < item.getPrice()) {
            vm.notifyObservers("Insufficient balance");
            return;
        }

        vm.deductBalance(item.getPrice());
        vm.setState(vm.getDispensingState());
        vm.dispense(slot);
    }

    @Override
    public void cancel() {
        vm.returnChange();
        vm.setState(vm.getIdleState());
    }
}
