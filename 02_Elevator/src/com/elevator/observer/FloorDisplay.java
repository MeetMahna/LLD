package com.elevator.observer;

import com.elevator.enums.Direction;
import com.elevator.enums.ElevatorState;

public class FloorDisplay implements ElevatorEventListener {

    private final int floor;

    public FloorDisplay(int floor) {
        this.floor = floor;
    }

    @Override
    public void onElevatorStateChanged(
            int elevatorId,
            int floor,
            Direction direction,
            ElevatorState state) {

        System.out.println(
                "[Display Floor " + this.floor + "] Elevator " +
                        elevatorId +
                        " Floor=" + floor +
                        " Dir=" + direction +
                        " State=" + state
        );
    }
}
