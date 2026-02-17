package vendingmachine.command;

import vendingmachine.machine.VendingMachine;

public class InsertMoneyCommand implements Command {

    private final VendingMachine vm;
    private final int amount;

    public InsertMoneyCommand(VendingMachine vm, int amount) {
        this.vm = vm;
        this.amount = amount;
    }

    @Override
    public void execute() {
        vm.insertMoney(amount);
    }
}
