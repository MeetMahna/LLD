package vendingmachine.command;

import vendingmachine.machine.VendingMachine;

public class SelectSlotCommand implements Command {

    private final VendingMachine vm;
    private final int slotNumber;

    public SelectSlotCommand(VendingMachine vm, int slotNumber) {
        this.vm = vm;
        this.slotNumber = slotNumber;
    }

    @Override
    public void execute() {
        vm.selectSlot(slotNumber);
    }
}
