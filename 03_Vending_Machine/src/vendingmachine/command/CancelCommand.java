package vendingmachine.command;

import vendingmachine.machine.VendingMachine;

public class CancelCommand implements Command {

    private final VendingMachine vm;

    public CancelCommand(VendingMachine vm) {
        this.vm = vm;
    }

    @Override
    public void execute() {
        vm.cancel();
    }
}
