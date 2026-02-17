package vendingmachine.state;

import vendingmachine.machine.VendingMachine;

public class DispensingState implements State {

    private final VendingMachine vm;

    public DispensingState(VendingMachine vm) {
        this.vm = vm;
    }

    @Override
    public void insertMoney(int amount) {
        vm.notifyObservers("Please wait...");
    }

    @Override
    public void selectSlot(int slotNumber) {
        vm.notifyObservers("Please wait...");
    }

    @Override
    public void cancel() {
        vm.notifyObservers("Cannot cancel now");
    }
}
