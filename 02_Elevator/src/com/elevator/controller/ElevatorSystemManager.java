package com.elevator.controller;

import com.elevator.command.ElevatorCommand;
import com.elevator.enums.Direction;
import com.elevator.observer.ElevatorEventListener;
import com.elevator.strategy.DirectionAwareStrategy;
import com.elevator.strategy.SchedulingStrategy;
import com.elevator.utility.Elevator;

import java.util.*;
import java.util.concurrent.*;

public class ElevatorSystemManager {

    private static final ElevatorSystemManager INSTANCE = new ElevatorSystemManager();

    public static ElevatorSystemManager getInstance() {
        return INSTANCE;
    }

    private final List<Elevator> elevators = new ArrayList<>();
    private final Queue<ElevatorCommand> commandQueue = new ConcurrentLinkedQueue<>();
    private SchedulingStrategy strategy = new DirectionAwareStrategy();

    private ElevatorSystemManager() {}

    public void init(int elevatorCount, List<ElevatorEventListener> listeners) {
        for (int i = 0; i < elevatorCount; i++) {
            Elevator e = new Elevator(i);
            for (ElevatorEventListener l : listeners) {
                e.addListener(l);
            }
            elevators.add(e);
        }
    }

    public void setStrategy(SchedulingStrategy strategy) {
        this.strategy = strategy;
    }

    public void submitCommand(ElevatorCommand cmd) {
        commandQueue.add(cmd);
    }

    public void processCommands() {
        while (!commandQueue.isEmpty()) {
            commandQueue.poll().execute();
        }
    }

    public void processExternalRequest(int floor, Direction direction) {
        Elevator e = strategy.selectElevator(elevators, floor, direction);
        System.out.println("Elevator " + e.getId() + " -> Floor " + floor);
        e.addStop(floor);
    }

    public void processInternalRequest(int elevatorId, int floor) {
        elevators.get(elevatorId).addStop(floor);
    }

    public void step() {
        processCommands();
        for (Elevator e : elevators) e.step();
    }
}
