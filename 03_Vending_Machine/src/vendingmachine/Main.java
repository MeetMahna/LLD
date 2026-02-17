package vendingmachine;

import vendingmachine.command.*;
import vendingmachine.machine.VendingMachine;
import vendingmachine.model.*;
import vendingmachine.observer.ConsoleDisplay;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        VendingMachine vm = VendingMachine.getInstance();
        vm.addObserver(new ConsoleDisplay());

        // Setup slots
        Slot s1 = new Slot(1, 5);
        s1.addItem(new Item("Coke", 25), 3);

        Slot s2 = new Slot(2, 5);
        s2.addItem(new Item("Water", 20), 4);

        vm.addSlot(s1);
        vm.addSlot(s2);

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {

            System.out.println("\n=== VENDING MACHINE ===");
            System.out.println("1. Show Slots");
            System.out.println("2. Insert Money");
            System.out.println("3. Select Slot");
            System.out.println("4. Cancel");
            System.out.println("5. Exit");

            switch (sc.nextInt()) {

                case 1:
                    vm.getAllSlots().forEach(slot ->
                        System.out.println(
                            "Slot " + slot.getSlotNumber() +
                            " -> " + slot.getItem() +
                            " | Qty=" + slot.getQuantity()
                        )
                    );
                    break;

                case 2:
                    System.out.print("Amount: ");
                    new InsertMoneyCommand(vm, sc.nextInt()).execute();
                    break;

                case 3:
                    System.out.print("Slot number: ");
                    new SelectSlotCommand(vm, sc.nextInt()).execute();
                    break;

                case 4:
                    new CancelCommand(vm).execute();
                    break;

                case 5:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }

        sc.close();
    }
}
