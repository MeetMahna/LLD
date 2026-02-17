package com.elevator.utility;

import com.elevator.enums.Direction;
import com.elevator.enums.ElevatorState;
import com.elevator.observer.ElevatorEventListener;

import java.util.*;

public class Elevator {

    private final int id;
    private int currentFloor = 0;
    private Direction direction = Direction.IDLE;
    private ElevatorState state = ElevatorState.IDLE;
    private final TreeSet<Integer> upStops = new TreeSet<>();
    private final TreeSet<Integer> downStops = new TreeSet<>(Collections.reverseOrder());

    private final List<ElevatorEventListener> listeners = new ArrayList<>();

    public Elevator(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public boolean isIdle() {
        return upStops.isEmpty() && downStops.isEmpty();
    }

    public void addListener(ElevatorEventListener l) {
        listeners.add(l);
    }

    private void notifyListeners() {
        for (ElevatorEventListener l : listeners) {
            l.onElevatorStateChanged(id, currentFloor, direction, state);
        }
    }

    public void addStop(int floor) {
        if (floor > currentFloor) upStops.add(floor);
        else downStops.add(floor);
    }

    public void step() {
        chooseDirection();
        if (direction == Direction.UP) moveUp();
        else if (direction == Direction.DOWN) moveDown();
        notifyListeners();
    }

    private void chooseDirection() {
        if (direction == Direction.IDLE) {
            if (!upStops.isEmpty()) direction = Direction.UP;
            else if (!downStops.isEmpty()) direction = Direction.DOWN;
        }
    }

    private void moveUp() {
        if (upStops.isEmpty()) {
            direction = Direction.DOWN;
            return;
        }
        state = ElevatorState.MOVING;
        currentFloor++;
        if (upStops.contains(currentFloor)) {
            openDoor();
            upStops.remove(currentFloor);
        }
    }

    private void moveDown() {
        if (downStops.isEmpty()) {
            direction = Direction.UP;
            return;
        }
        state = ElevatorState.MOVING;
        currentFloor--;
        if (downStops.contains(currentFloor)) {
            openDoor();
            downStops.remove(currentFloor);
        }
    }

    private void openDoor() {
        state = ElevatorState.DOOR_OPEN;
        System.out.println("Elevator " + id + " opened at floor " + currentFloor);
    }
}
