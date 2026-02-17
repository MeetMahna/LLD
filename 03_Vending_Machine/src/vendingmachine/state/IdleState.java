package vendingmachine.state;

import vendingmachine.machine.VendingMachine;

public class IdleState implements State {

    private final VendingMachine vm;

    public IdleState(VendingMachine vm) {
        this.vm = vm;
    }

    @Override
    public void insertMoney(int amount) {
        vm.addBalance(amount);
        vm.setState(vm.getHasMoneyState());
    }

    @Override
    public void selectSlot(int slotNumber) {
        vm.notifyObservers("Insert money first");
    }

    @Override
    public void cancel() {
        vm.notifyObservers("Nothing to cancel");
    }
}
