package com.elevator;

import com.elevator.command.*;
import com.elevator.controller.ElevatorSystemManager;
import com.elevator.enums.Direction;
import com.elevator.observer.*;
import com.elevator.strategy.*;

import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        // Setup displays (Observer)
        List<ElevatorEventListener> listeners = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            listeners.add(new FloorDisplay(i));
        }

        // Initialize system
        ElevatorSystemManager manager = ElevatorSystemManager.getInstance();

        manager.init(3, listeners);

        boolean running = true;

        while (running) {

            System.out.println("\n===== Elevator Control Menu =====");
            System.out.println("1. External Request UP");
            System.out.println("2. External Request DOWN");
            System.out.println("3. Internal Request");
            System.out.println("4. Change Scheduling Strategy");
            System.out.println("5. Run Simulation Tick");
            System.out.println("6. Exit");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter floor: ");
                    int upFloor = scanner.nextInt();
                    manager.submitCommand(new ExternalRequestCommand(upFloor, Direction.UP));
                    break;

                case 2:
                    System.out.print("Enter floor: ");
                    int downFloor = scanner.nextInt();
                    manager.submitCommand(new ExternalRequestCommand(downFloor, Direction.DOWN));
                    break;

                case 3:
                    System.out.print("Enter elevator id: ");
                    int eid = scanner.nextInt();

                    System.out.print("Enter destination floor: ");
                    int dest = scanner.nextInt();
                    manager.submitCommand(new InternalRequestCommand(eid, dest));
                    break;

                case 4:
                    System.out.println("Select Strategy:");
                    System.out.println("1 → Nearest");
                    System.out.println("2 → Direction Aware");

                    int strat = scanner.nextInt();

                    if (strat == 1) {
                        manager.setStrategy(new NearestElevatorStrategy());
                        System.out.println("Switched to Nearest Strategy");
                    } else {
                        manager.setStrategy(new DirectionAwareStrategy());
                        System.out.println("Switched to Direction Aware Strategy");
                    }
                    break;

                case 5:
                    // One simulation step
                    manager.step();
                    break;

                case 6:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        scanner.close();
        System.out.println("System Stopped");
    }
}
